package ru.butakov.people;

public final class Name {
    private final String firstName;
    private final String patronymic;
    private final String surname;

    public Name(String firstName, String patronymic, String surname) {
        if (isEmpty(firstName) && isEmpty(patronymic) && isEmpty(surname)) {
            throw new IllegalArgumentException("Имя должно содержать хотя бы одну часть");
        }

        this.firstName = firstName;
        this.patronymic = patronymic;
        this.surname = surname;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public String getSurname() {
        return surname;
    }

    @Override
    public String toString() {
        String result = "";

        if (!isEmpty(surname)) {
            result += surname;
        }
        if (!isEmpty(firstName)) {
            result += (result.isEmpty() ? "" : " ") + firstName;
        }
        if (!isEmpty(patronymic)) {
            result += (result.isEmpty() ? "" : " ") + patronymic;
        }

        return result;
    }


    
    private static boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }
}
