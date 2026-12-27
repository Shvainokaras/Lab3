
package ru.butakov.secret;

import java.util.Random;

public class Secret {
    private String text;
    private final String keeper;
    private final Secret previous;
    private Secret next;

    private static final String SYMBOLS = "0123456789";
    private static final Random random = new Random();

    public Secret(String keeper, String text) {
        if (keeper == null || keeper.isEmpty() || text == null) {
            throw new IllegalArgumentException("Укажите хранителя и текст");
        }

        this.keeper = keeper;
        this.text = text;
        this.previous = null;
    }

    public Secret(Secret previous, String keeper) {
        if (previous == null || keeper == null || keeper.isEmpty()) {
            throw new IllegalArgumentException("Укажите предыдущий секрет и хранителя");
        }
        if (previous.next != null) {
            throw new IllegalStateException("Секрет уже передан");
        }

        System.out.println(previous.keeper + " сказал что " + previous.text);

        this.keeper = keeper;
        this.previous = previous;
        this.text = addSymbols(previous.text);
        previous.next = this;
    }

    private String addSymbols(String source) {
        int count = random.nextInt(source.length() / 10 + 1);
        StringBuilder result = new StringBuilder(source);

        for (int i = 0; i < count; i++) {
            int position = random.nextInt(result.length() + 1);
            char symbol = SYMBOLS.charAt(random.nextInt(SYMBOLS.length()));
            result.insert(position, symbol);
        }

        return result.toString();
    }

    public int getNumber() {
        int number = 1;
        Secret secret = this;

        while (secret.previous != null) {
            number++;
            secret = secret.previous;
        }

        return number;
    }

    public int getPeopleAfter() {
        int count = 0;
        Secret secret = next;

        while (secret != null) {
            count++;
            secret = secret.next;
        }

        return count;
    }

    private Secret getSecret(int offset) {
        Secret secret = this;

        if (offset > 0) {
            for (int i = 0; i < offset && secret != null; i++) {
                secret = secret.next;
            }
        } else {
            for (int i = 0; i > offset && secret != null; i--) {
                secret = secret.previous;
            }
        }

        return secret;
    }

    public String getKeeper(int offset) {
        Secret secret = getSecret(offset);
        return secret == null ? null : secret.keeper;
    }

    public int getLengthDifference(int offset) {
        Secret secret = getSecret(offset);

        if (secret == null) {
            throw new IllegalArgumentException("Такого хранителя нет");
        }

        return secret.text.length() - text.length();
    }

    @Override
    public String toString() {
        return keeper + ": это секрет!";
    }
}
