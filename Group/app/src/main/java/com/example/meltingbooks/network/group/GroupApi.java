package com.example.meltingbooks.network.group;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface GroupApi {
    //그룹 생성
    @POST("/api/groups")
    Call<GroupSingleList> createGroup(@Body Group group);

    //그룹 검색
    @GET("/api/groups/search")
    Call<GroupAllList> searchGroups(
            @Query("keyword") String keyword,
            @Query("category") String category
    );

    //그룹 id
    @GET("/api/groups/{id}")
    Call<GroupSingleList> getGroupById(@Path("id") int groupId);
}
