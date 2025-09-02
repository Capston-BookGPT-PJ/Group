package com.example.meltingbooks.network.group;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.example.meltingbooks.network.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;

public class GroupController {

    private static final String TAG = "GroupController";
    private GroupApi groupApi;

    public GroupController(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("auth", Context.MODE_PRIVATE);
        String token = prefs.getString("jwt", null);

        if (token == null) {
            Log.e(TAG, "JWT 토큰이 없습니다.");
            return;
        }

        groupApi = ApiClient.getClient(token).create(GroupApi.class);
    }

    // 그룹 생성
    public void createGroup(Group group, Callback<GroupSingleList> callback) {
        if (groupApi == null) return;

        Call<GroupSingleList> call = groupApi.createGroup(group);
        call.enqueue(callback);
    }

    // 그룹 검색
    public void searchGroups(String keyword, String category, Callback<GroupAllList> callback) {
        if (groupApi == null) return;

        Call<GroupAllList> call = groupApi.searchGroups(keyword, category);
        call.enqueue(callback);
    }

    // 단일 그룹 조회->그룹 프로필 조회
    public void getGroupById(int groupId, Callback<GroupSingleList> callback) {
        if (groupApi == null) return;

        Call<GroupSingleList> call = groupApi.getGroupById(groupId);
        call.enqueue(callback);
    }

    public void getAllGroups(String keyword, String category, Callback<GroupAllList> callback) {
        if (groupApi == null) return;

        Call<GroupAllList> call = groupApi.searchGroups(keyword, category); // 전체 리스트 API 호출
        call.enqueue(callback);
    }


}
