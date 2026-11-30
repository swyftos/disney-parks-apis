package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface FutureCruiseContentViewModelCallback {
    void onError();

    void onSuccess(List<FutureCruiseSection> sections);
}
