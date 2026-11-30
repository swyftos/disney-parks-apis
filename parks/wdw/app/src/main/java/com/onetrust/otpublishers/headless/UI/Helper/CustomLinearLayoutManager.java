package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/Helper/CustomLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
public final class CustomLinearLayoutManager extends LinearLayoutManager {
    public final void onLayoutChildren(@NotNull RecyclerView.x xVar, @NotNull RecyclerView.c0 c0Var) {
        Intrinsics.checkNotNullParameter(xVar, "recycler");
        Intrinsics.checkNotNullParameter(c0Var, "state");
        try {
            super.onLayoutChildren(xVar, c0Var);
        } catch (IndexOutOfBoundsException e) {
            OTLogger.g(null, "error in layoutManger" + e.getMessage());
        }
    }
}
