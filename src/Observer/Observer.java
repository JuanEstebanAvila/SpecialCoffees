package Observer;

import Subject.Subject;

public interface Observer {
    void update(Subject subject);

    void createUser(int id, String name);
}
