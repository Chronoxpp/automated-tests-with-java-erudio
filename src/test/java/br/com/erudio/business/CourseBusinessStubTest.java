package br.com.erudio.business;

import br.com.erudio.service.CourseService;
import br.com.erudio.service.stubs.CourseServiceStub;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourseBusinessStubTest
{
    @Test
    void testCoursesRelatedToSpring_When_UsingAStub()
    {
        //Given
        final int quantidadeEsperadaDeCursosRelacionadosASpring = 4;
        CourseService stubService = new CourseServiceStub();
        CourseBusiness business = new CourseBusiness(stubService);

        //When
        var filteredCourses = business.retrieveCoursesRelatedToSpring("Leandro");

        //Then
        assertEquals(quantidadeEsperadaDeCursosRelacionadosASpring, filteredCourses.size());
    }

    @Test
    void testCoursesRelatedToSpring_When_UsingAFooBarStudent()
    {
        //Given
        final int quantidadeEsperadaDeCursosRelacionadosASpring = 0;
        CourseService stubService = new CourseServiceStub();
        CourseBusiness business = new CourseBusiness(stubService);

        //When
        var filteredCourses = business.retrieveCoursesRelatedToSpring("Foo Bar");

        //Then
        assertEquals(quantidadeEsperadaDeCursosRelacionadosASpring, filteredCourses.size());
    }
}
