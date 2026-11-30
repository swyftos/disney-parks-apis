package com.disney.wdpro.commerce.admissionsoverview;

import android.content.Context;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.AdmissionsOverviewResponse;
import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0001H\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0019H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionsOverviewLocalContext;", "", "context", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/Context;Lcom/google/gson/Gson;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "admissionsOverviewResponse", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "getAdmissionsOverviewResponse", "()Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "setAdmissionsOverviewResponse", "(Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;)V", "loadMockData", "", "file", "", "clazz", "Ljava/lang/Class;", "convertResponse", "response", "readFile", "Ljava/io/Reader;", "resId", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class AdmissionsOverviewLocalContext {

    @Nullable
    private AdmissionsOverviewResponse admissionsOverviewResponse;

    @NotNull
    private Context context;

    @NotNull
    private Gson gson;

    public AdmissionsOverviewLocalContext(@NotNull Context context, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.context = context;
        this.gson = gson;
    }

    private final void convertResponse(Object response) {
        if (response instanceof AdmissionsOverviewResponse) {
            this.admissionsOverviewResponse = (AdmissionsOverviewResponse) response;
        }
    }

    private final Reader readFile(Context context, int resId) {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resId);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return new InputStreamReader(inputStreamOpenRawResource, Charset.forName(ViewAndSignAgreementFragment.UTF_8));
    }

    @Nullable
    public final AdmissionsOverviewResponse getAdmissionsOverviewResponse() {
        return this.admissionsOverviewResponse;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final Gson getGson() {
        return this.gson;
    }

    public final void loadMockData(int file, @Nullable Class<?> clazz) {
        Gson gson = this.gson;
        Reader file2 = readFile(this.context, file);
        Object objFromJson = gson == null ? gson.fromJson(file2, clazz) : GsonInstrumentation.fromJson(gson, file2, clazz);
        Intrinsics.checkNotNull(objFromJson);
        convertResponse(objFromJson);
    }

    public final void setAdmissionsOverviewResponse(@Nullable AdmissionsOverviewResponse admissionsOverviewResponse) {
        this.admissionsOverviewResponse = admissionsOverviewResponse;
    }

    public final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setGson(@NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }
}
