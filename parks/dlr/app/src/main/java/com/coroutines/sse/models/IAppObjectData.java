package com.coroutines.sse.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/models/IAppObjectData;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface IAppObjectData {
    @Nullable
    String getType();

    void setType(@Nullable String str);
}
