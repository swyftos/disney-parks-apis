package com.disney.wdpro.support.widget.video;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VideoDisneyView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/widget/video/RepeatMode;", "", FeatureFlag.ID, "", "(Ljava/lang/String;II)V", "getId", "()I", "ONE", "LOOP", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum RepeatMode {
    ONE(0),
    LOOP(1);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int id;

    RepeatMode(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    /* JADX INFO: compiled from: VideoDisneyView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/widget/video/RepeatMode$Companion;", "", "()V", "getRepeatModeById", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", FeatureFlag.ID, "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nVideoDisneyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoDisneyView.kt\ncom/disney/wdpro/support/widget/video/RepeatMode$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,451:1\n1#2:452\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RepeatMode getRepeatModeById(int id) {
            RepeatMode repeatMode;
            RepeatMode[] repeatModeArrValues = RepeatMode.values();
            int length = repeatModeArrValues.length - 1;
            if (length < 0) {
                repeatMode = null;
                break;
            }
            while (true) {
                int i = length - 1;
                repeatMode = repeatModeArrValues[length];
                if (repeatMode.getId() == id) {
                    break;
                }
                if (i < 0) {
                    repeatMode = null;
                    break;
                }
                length = i;
            }
            Intrinsics.checkNotNull(repeatMode);
            return repeatMode;
        }
    }
}
