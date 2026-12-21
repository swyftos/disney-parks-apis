package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.onboard.data.content.model.Port;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface DisneyPortMapDao {
    LiveData<String> getDisneyPortMapImageUrlLiveData(String portId);

    LiveData<Port> getPortDataLiveData(String portId);

    LiveData<String> getPortNameUrlLiveData(String portId);
}
