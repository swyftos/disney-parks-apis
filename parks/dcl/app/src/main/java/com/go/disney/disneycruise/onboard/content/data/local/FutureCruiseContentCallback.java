package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;

/* JADX INFO: loaded from: classes5.dex */
public interface FutureCruiseContentCallback {
    void onError();

    void onSuccess(Template template);
}
