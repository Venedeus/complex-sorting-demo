package my.shvetsov.comparator;

import java.util.Comparator;
import java.util.Objects;
import my.shvetsov.model.User;

public class UserComparator implements Comparator<User> {

  @Override
  public int compare(User o1, User o2) {
    if (Objects.isNull(o1.getName()) && Objects.isNull(o2.getName())) {
      return Integer.compare(o1.getAge(), o2.getAge());
    }

    if (Objects.isNull(o1.getName())) {
      return 1;
    }

    if (Objects.isNull(o2.getName())) {
      return -1;
    }

    if (o1.getName().compareTo(o2.getName()) != 0) {
      return o1.getName().compareTo(o2.getName());
    } else {
      return Integer.compare(o1.getAge(), o2.getAge());
    }
  }
}
