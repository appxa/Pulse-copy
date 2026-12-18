package com.appxa.pulsemusic.interfaces;

import com.appxa.pulsemusic.model.ArtistModel;

import java.util.List;

public interface ArtistDataFetchCompletionCallback {

    void onTaskComplete(List<ArtistModel> data);
}
