package com.ranjeet.chat.repositories;

import com.ranjeet.chat.entities.Room;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

@Component
public interface RoomRepository extends MongoRepository<Room, String> {

    //get room using room id

    Room findByRoomId(String roomId);
}
