package com.social.media;

import com.social.media.model.SocialGroup;
import com.social.media.model.SocialPost;
import com.social.media.model.SocialProfile;
import com.social.media.model.SocialUser;
import com.social.media.repository.GroupRepository;
import com.social.media.repository.PostRepository;
import com.social.media.repository.ProfileRepository;
import com.social.media.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final GroupRepository groupRepository;

    public DataInitializer(PostRepository postRepository, UserRepository userRepository, ProfileRepository profileRepository, GroupRepository groupRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.groupRepository = groupRepository;
    }

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
//            Create Some Users

            SocialUser user1 = new SocialUser();
            SocialUser user2 = new SocialUser();
            SocialUser user3 = new SocialUser();
//            Save users to database
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);
//            Social Group
            SocialGroup group1 = new SocialGroup();
            SocialGroup group2 = new SocialGroup();


            group1.getSocialUsers().add(user1);
            group1.getSocialUsers().add(user2);

            group2.getSocialUsers().add(user2);
            group2.getSocialUsers().add(user3);
            groupRepository.save(group1);
            groupRepository.save(group2);

    //            associate users to groups
            user1.getGroups().add(group1);
            user2.getGroups().add(group1);

            user2.getGroups().add(group2);
            user3.getGroups().add(group2);

            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

//            Social Posts
            SocialPost post1 = new SocialPost();
            SocialPost post2 = new SocialPost();
            SocialPost post3 = new SocialPost();

            post1.setSocialUser(user1);
            post2.setSocialUser(user2);
            post3.setSocialUser(user3);

            postRepository.save(post1);
            postRepository.save(post2);
            postRepository.save(post3);

//            Social Profile
            SocialProfile profile1 = new SocialProfile();
            SocialProfile profile2 = new SocialProfile();
            SocialProfile profile3 = new SocialProfile();

            profile1.setSocialUser(user1);
            profile2.setSocialUser(user2);
            profile3.setSocialUser(user3);

            profileRepository.save(profile1);
            profileRepository.save(profile2);
            profileRepository.save(profile3);


        };
    }

}
