src/main/java/com/trello/
│
├── config/
│   └── SecurityConfig.java
│
├── controller/
│   ├── WorkspaceController.java
│   ├── BoardController.java
│   ├── CardController.java
│   └── UserController.java
│
├── service/
│   ├── WorkspaceService.java
│   ├── BoardService.java
│   ├── CardService.java
│   └── UserService.java
│
├── repository/
│   ├── WorkspaceRepository.java
│   ├── BoardRepository.java
│   ├── CardRepository.java
│   └── UserRepository.java
│
├── model/
│   ├── Workspace.java
│   ├── Board.java
│   ├── BoardList.java
│   ├── Card.java
│   ├── User.java
│   ├── Comment.java
│   ├── Attachment.java
│   └── enums/
│
├── dto/
│   ├── request/
│   └── response/
│
├── mapper/
│
├── exception/
│
└── TrelloApplication.java







src/main/java/com/ecommerce/project/
│
├── model/
│   ├── Workspace.java
│   ├── Board.java
│   ├── BoardList.java
│   ├── Card.java
│   ├── User.java
│   ├── BoardMember.java
│   ├── WorkspaceMember.java
│   ├── Attachment.java
│   ├── Label.java
│   ├── Checklist.java
│   ├── ChecklistItem.java
│   ├── Comment.java
│   ├── Activity.java
│   ├── Notification.java
│   │
│   └── enums/
│       ├── BoardRole.java
│       └── WorkspaceRole.java









repository/
│
├── WorkspaceRepository.java
├── BoardRepository.java
├── BoardListRepository.java
├── CardRepository.java
├── UserRepository.java
├── BoardMemberRepository.java
├── WorkspaceMemberRepository.java
├── AttachmentRepository.java
├── LabelRepository.java
├── ChecklistRepository.java
├── ChecklistItemRepository.java
├── CommentRepository.java
├── ActivityRepository.java
└── NotificationRepository.java










controller/
│
├── WorkspaceController.java
├── BoardController.java
├── BoardListController.java
├── CardController.java
├── UserController.java
├── AuthenticationController.java
├── BoardMemberController.java
├── WorkspaceMemberController.java
├── AttachmentController.java
├── LabelController.java
├── ChecklistController.java
├── ChecklistItemController.java
├── CommentController.java
├── ActivityController.java
└── NotificationController.java









package com.services;

import com.data.models.User;
import com.data.repositories.UserRepository;
import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.RegisterUserResponse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void registerUser_savesUserSuccessfully() {

        // Arrange
        RegisterUserRequest request = new RegisterUserRequest();

        request.setFullName("John Doe");
        request.setEmail("john@gmail.com");
        request.setPasswordHash("encoded-password");

        User savedUser = new User();

        savedUser.setFullName("John Doe");
        savedUser.setEmail("john@gmail.com");
        savedUser.setPasswordHash("encoded-password");

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        // Act
        RegisterUserResponse response =
                userService.registerUser(request);

        // Assert
        assertNotNull(response);

        verify(userRepository, times(1))
                .save(any(User.class));
    }

    @Test
    void registerUser_shouldSaveCorrectUserDetails() {

        // Arrange
        RegisterUserRequest request = new RegisterUserRequest();

        request.setFullName("John Doe");
        request.setEmail("john@gmail.com");
        request.setPasswordHash("encoded-password");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        userService.registerUser(request);

        // Assert
        ArgumentCaptor<User> userCaptor =
                ArgumentCaptor.forClass(User.class);

        verify(userRepository).save(userCaptor.capture());

        User capturedUser = userCaptor.getValue();

        assertEquals("John Doe", capturedUser.getFullName());
        assertEquals("john@gmail.com", capturedUser.getEmail());
        assertEquals("encoded-password", capturedUser.getPasswordHash());
    }

    @Test
    void registerUser_shouldCallRepositoryOnlyOnce() {

        // Arrange
        RegisterUserRequest request = new RegisterUserRequest();

        request.setFullName("John Doe");
        request.setEmail("john@gmail.com");
        request.setPasswordHash("encoded-password");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        userService.registerUser(request);

        // Assert
        verify(userRepository, times(1))
                .save(any(User.class));
    }
}


