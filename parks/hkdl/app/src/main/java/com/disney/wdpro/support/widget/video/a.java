package com.disney.wdpro.support.widget.video;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/widget/video/a;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "I", "getId", "()I", "Companion", "a", "ONE", "LOOP", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a {
    ONE(0),
    LOOP(1);

    private final int id;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.support.widget.video.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/widget/video/a$a;", "", "<init>", "()V", "", "id", "Lcom/disney/wdpro/support/widget/video/a;", "a", "(I)Lcom/disney/wdpro/support/widget/video/a;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVideoDisneyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoDisneyView.kt\ncom/disney/wdpro/support/widget/video/RepeatMode$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,451:1\n1#2:452\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(int id) {
            a aVar;
            a[] aVarArrValues = a.values();
            int length = aVarArrValues.length - 1;
            if (length < 0) {
                aVar = null;
                break;
            }
            while (true) {
                int i = length - 1;
                aVar = aVarArrValues[length];
                if (aVar.getId() == id) {
                    break;
                }
                if (i < 0) {
                    aVar = null;
                    break;
                }
                length = i;
            }
            Intrinsics.checkNotNull(aVar);
            return aVar;
        }

        private Companion() {
        }
    }

    a(int i) {
        this.id = i;
    }

    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }
}
