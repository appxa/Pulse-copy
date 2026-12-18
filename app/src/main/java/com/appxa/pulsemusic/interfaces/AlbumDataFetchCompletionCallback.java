package com.appxa.pulsemusic.interfaces;


import com.appxa.pulsemusic.model.AlbumModel;

import java.util.List;

public interface AlbumDataFetchCompletionCallback {

    void onTaskComplete(List<AlbumModel> data);
}
