package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.onboard.data.content.model.Port;

/* JADX INFO: loaded from: classes5.dex */
public interface DisneyPortMapDao {
    LiveData<String> getDisneyPortMapImageUrlLiveData(String portId);

    LiveData<Port> getPortDataLiveData(String portId);

    LiveData<String> getPortNameUrlLiveData(String portId);
}
