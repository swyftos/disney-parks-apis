package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimationConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/util/AnimationConstants;", "", "<init>", "()V", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AnimationConstants {
    private static final Map<AppVoyageState, List<String>> ALL_ANIMATIONS;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> IN_VOYAGE_ANIMATIONS;

    /* JADX INFO: compiled from: AnimationConstants.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/util/AnimationConstants$Companion;", "", "<init>", "()V", "IN_VOYAGE_ANIMATIONS", "", "", "ALL_ANIMATIONS", "", "Lcom/go/disney/disneycruise/app/state/AppVoyageState;", "getALL_ANIMATIONS", "()Ljava/util/Map;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<AppVoyageState, List<String>> getALL_ANIMATIONS() {
            return AnimationConstants.ALL_ANIMATIONS;
        }
    }

    static {
        List<String> listListOf = CollectionsKt.listOf("ship_animation.json");
        IN_VOYAGE_ANIMATIONS = listListOf;
        ALL_ANIMATIONS = MapsKt.mapOf(TuplesKt.to(AppVoyageState.IN_VOYAGE, listListOf));
    }
}
