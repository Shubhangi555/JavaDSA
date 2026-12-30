package basics;

import java.util.List;

public final class Course {
    private final String name;
    private final List<String> topics;

    public Course(String name, List<String> topics){
        this.name = name;
        this.topics = List.copyOf(topics); //List.copyOf() creates an unmodifiable copy of the supplied list.
//            This means:
//            - Changes to the original list won't affect the Course.
//            - Callers cannot modify the Course's topics through the getter.
    }

    public String getName() {
        return name;
    }

    public List<String> getTopics(){
        return topics;
    }
}
