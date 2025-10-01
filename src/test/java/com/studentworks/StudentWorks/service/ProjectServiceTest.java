package com.studentworks.StudentWorks.service;

import com.studentworks.StudentWorks.model.Project;
import com.studentworks.StudentWorks.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectServiceImpl projectService;

    @Test
    void whenAddProject_thenProjectShouldBeSaved() {
        Project project = new Project();
        project.setName("Test Project");
        
        when(projectRepository.save(any(Project.class))).thenReturn(project);
        
        String result = projectService.addProject(project);
        
        assertEquals("Project added successfully!", result);
        verify(projectRepository, times(1)).save(project);
    }
}
