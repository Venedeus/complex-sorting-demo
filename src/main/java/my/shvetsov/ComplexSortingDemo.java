package my.shvetsov;

import com.github.javafaker.Faker;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.extern.slf4j.Slf4j;
import my.shvetsov.comparator.UserComparator;
import my.shvetsov.model.User;

@Slf4j
public class ComplexSortingDemo {

  private final int usersSize = 10;
  public static void main(String[] args) {
    ComplexSortingDemo demo = new ComplexSortingDemo();
    long start = System.currentTimeMillis();
    demo.demoStreamSorting();
    log.info("Stream sorting timing: {}", System.currentTimeMillis() - start);
    start = System.currentTimeMillis();
    demo.demoCustomComparatorSorting();
    log.info("Custom comparator sorting timing: {}", System.currentTimeMillis() - start);
    start = System.currentTimeMillis();
    demo.demoTreeSetSorting();
    log.info("TreeSet sorting timing: {}", System.currentTimeMillis() - start);
  }

  private void demoStreamSorting() {
    log.info("Sorting using Comparator build-in methods in the stream:");
    List<User> users = Stream.generate(this::createUser)
        .limit(usersSize)
        .sorted(Comparator
            .comparing(User::getName, Comparator.nullsLast(Comparator.naturalOrder()))
            .thenComparing(User::getAge))
        .toList();
    users.forEach(user -> log.info(user.toString()));
  }

  private void demoCustomComparatorSorting() {
    log.info("Sorting using a custom comparator:");
    List<User> users = Stream.generate(this::createUser)
        .limit(usersSize)
        .sorted(new UserComparator())
        .toList();
    users.forEach(user -> log.info(user.toString()));
  }

  private void demoTreeSetSorting() {
    log.info("Sorting using TreeSet:");
    Set<User> users = new TreeSet<>(new UserComparator());
    users.addAll(Stream.generate(this::createUser)
        .limit(usersSize)
        .collect(Collectors.toSet()));
    users.forEach(user -> log.info(user.toString()));
  }

  private User createUser() {
    String name = new SecureRandom().nextInt() % 10 != 0 ? new Faker().name().firstName() : null;
    int age = new SecureRandom().nextInt(1, 100);
    return new User(name, age);
  }
}