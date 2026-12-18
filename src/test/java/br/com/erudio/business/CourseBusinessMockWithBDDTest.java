package br.com.erudio.business;

import br.com.erudio.service.CourseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.BDDMockito.given;
import static org.hamcrest.Matchers.*;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.*;

public class CourseBusinessMockWithBDDTest
{
    CourseService mockService;
    CourseBusiness business;
    List<String> expectedCourses;

    @BeforeEach
    void setUp()
    {
        mockService = mock(CourseService.class);
        business = new CourseBusiness(mockService);
        expectedCourses = Arrays.asList(
            "REST API's RESTFul do 0 à Azure com ASP.NET Core 5 e Docker",
            "Agile Desmistificado com Scrum, XP, Kanban e Trello",
            "Spotify Engineering Culture Desmistificado",
            "REST API's RESTFul do 0 à AWS com Spring Boot 3 Java e Docker",
            "Docker do Zero à Maestria - Contêinerização Desmistificada",
            "Docker para Amazon AWS Implante Apps Java e .NET com Travis CI",
            "Microsserviços do 0 com Spring Cloud, Spring Boot e Docker",
            "Arquitetura de Microsserviços do 0 com ASP.NET, .NET 6 e C#",
            "REST API's RESTFul do 0 à AWS com Spring Boot 3 Kotlin e Docker",
            "Kotlin para DEV's Java: Aprenda a Linguagem Padrão do Android",
            "Microsserviços do 0 com Spring Cloud, Kotlin e Docker"
        );
    }

    @Test
    void testCoursesRelatedToSpring_When_UsingAMock()
    {
        //Given
        final int quantidadeEsperadaDeCursosRelacionadosASpring = 4;

        given(mockService.retrieveCourses("Leandro"))
            .willReturn(expectedCourses);

        //When
        var filteredCourses = business.retrieveCoursesRelatedToSpring("Leandro");

        //Then
        assertThat(filteredCourses.size(), is(quantidadeEsperadaDeCursosRelacionadosASpring));
    }

    @Test
    @DisplayName("Delete courses not related to Spring using mockito should call method deleteCourse")
    void testDeleteCoursesNotRelatedToSpring_UsingMockitoVerify_Should_CallMethod_deleteCourse()
    {
        //Given
        final int quantidadeEsperadaDeCursosRelacionadosASpring = 4;

        given(mockService.retrieveCourses("Leandro"))
            .willReturn(expectedCourses);

        //When
        business.deleteCoursesNotRelatedToSpring("Leandro");

        //Then
        verify(mockService).deleteCourse("Agile Desmistificado com Scrum, XP, Kanban e Trello");
        verify(mockService, never()).deleteCourse("REST API's RESTFul do 0 à AWS com Spring Boot 3 Java e Docker");
    }

    @Test
    @DisplayName("Delete courses not related to Spring capturing arguments should call method deleteCourse V2")
    void testDeleteCoursesNotRelatedToSpring_CapturingArguments_Should_CallMethod_deleteCourseV2()
    {
        //Given
        String agileCourse = "Agile Desmistificado com Scrum, XP, Kanban e Trello";

        final int quantidadeEsperadaDeCursosRelacionadosASpring = 4;

        expectedCourses = Arrays.asList(
            "Agile Desmistificado com Scrum, XP, Kanban e Trello",
            "REST API's RESTFul do 0 à AWS com Spring Boot 3 Java e Docker"
        );

        given(mockService.retrieveCourses("Leandro"))
            .willReturn(expectedCourses);

        ArgumentCaptor<String> argumentCaptor = ArgumentCaptor.forClass(String.class);

        //When
        business.deleteCoursesNotRelatedToSpring("Leandro");

        //Then
        then(mockService)
            .should()
                .deleteCourse(argumentCaptor.capture());
        assertThat(argumentCaptor.getValue(), is(agileCourse));
    }
}
