package com.tlahui.user;

import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserFakerDAS implements IUserDAO{
    private static final List<User> users = new ArrayList<>();

    static {
        Faker faker = new Faker();

        users.add(new User(UUID.fromString("783ffe6c-82a9-47f5-a153-c24b902258d9"), faker.name().fullName()));
        users.add(new User(UUID.fromString("a7acec56-3629-4a7e-9229-d69162ba1d63"), faker.name().fullName()));
        users.add(new User(UUID.fromString("d6720c5c-3753-4882-84cf-a4c71a1ff068"), faker.name().fullName()));
        users.add(new User(UUID.fromString("8f9bb8a7-8524-416e-a065-3e0a2a8793ee"), faker.name().fullName()));
        users.add(new User(UUID.fromString("416b4350-ec0c-428b-8f85-b56c60ea5e88"), faker.name().fullName()));
        users.add(new User(UUID.fromString("4811910c-b3ad-488f-b862-220d97897880"), faker.name().fullName()));
        users.add(new User(UUID.fromString("ea0803bc-6320-4344-be30-498759dea37b"), faker.name().fullName()));
        users.add(new User(UUID.fromString("db658c49-b60d-44a1-8db6-c1ae3193c3dc"), faker.name().fullName()));
        users.add(new User(UUID.fromString("686c4281-d06b-4000-b645-513e6f5a1bbf"), faker.name().fullName()));
        users.add(new User(UUID.fromString("26ddfe73-4752-4e9d-b81f-3d191da435de"), faker.name().fullName()));
        users.add(new User(UUID.fromString("e50b0476-945d-4e23-9115-ef634a60212e"), faker.name().fullName()));
        users.add(new User(UUID.fromString("ef41144d-e3fb-4610-aed3-cc678ec583a1"), faker.name().fullName()));
        users.add(new User(UUID.fromString("9b77ff6c-1414-4ef1-962a-a1655d059a1e"), faker.name().fullName()));
        users.add(new User(UUID.fromString("ad91af88-5dd1-4170-af64-8ee5f1e28775"), faker.name().fullName()));
        users.add(new User(UUID.fromString("48330074-531b-44c0-886b-2e247b00a5f7"), faker.name().fullName()));
        users.add(new User(UUID.fromString("822b84b9-59ee-4f06-b2c7-7e85348e6c68"), faker.name().fullName()));
        users.add(new User(UUID.fromString("2eb7e973-faf7-40a6-9398-17337ec2fcab"), faker.name().fullName()));
        users.add(new User(UUID.fromString("4d0ef36d-5fa5-40ad-80ae-5a693de288b4"), faker.name().fullName()));
        users.add(new User(UUID.fromString("812027dc-e445-4924-ba03-54a3b70ed3c9"), faker.name().fullName()));
        users.add(new User(UUID.fromString("c78673a3-7670-44f3-bcf4-06541f4cc0d7"), faker.name().fullName()));
        users.add(new User(UUID.fromString("4f26dfdd-7917-4b96-94bf-cac704fe4027"), faker.name().fullName()));


    }

    @Override
    public List<User> getUsers() {
        return users;
    }
}
