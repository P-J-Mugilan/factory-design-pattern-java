package com.onrender.pjmugilan.builder.design.with;

import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class User {
        private String name;
        private int age;
        private String email;
        private String phone;
        private String address;
        private String gender;
        private String company;
        private String designation;




        public static void main(String[] args) {

                /**
                 * Easy to read
                 * Easy to maintain
                 * Optional fields are simple
                 * No constructor confusion
                 *
                 *
                 * Example :
                 *      Ordering a burger
                 *      Without Builder :
                 *      >       "Give me burger,cheese,onion,tomato,extra cheese,mushroom...."
                 *              you must remember the exact order
                 *
                 *      With Builder :
                 *      >       The order doesn't matter
                 *              only add what you want
                 *
                 */
                User user = new UserBuilder()
                        .age(20)
                        .name("surya")
                        .address("chennai")
                        .build();

                User user1 = new UserBuilder()
                        .name("vijay")
                        .company("goole")
                        .designation("software developer")
                        .build();

                System.out.println(user.toString());
                System.out.println(user1.toString());
        }

}
