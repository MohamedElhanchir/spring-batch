package ma.elhanchir.batch.processor;

import ma.elhanchir.batch.entity.Student;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

public class StudentProcessor implements ItemProcessor<Student, Student> {

    @Override
    public @Nullable Student process(Student item) throws Exception {
        item.setId(null);
        return item;
    }
}
