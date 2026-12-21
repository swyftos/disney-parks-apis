package com.braze.enums;

import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.support.BrazeLogger;
import java.util.Iterator;
import java.util.Locale;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/braze/enums/DelayedInitializationAnalyticsBehavior;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DROP", "QUEUE", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum DelayedInitializationAnalyticsBehavior {
    DROP("DROP"),
    QUEUE("QUEUE");

    private final String value;
    private static final /* synthetic */ Ea.a $ENTRIES = Ea.b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/braze/enums/DelayedInitializationAnalyticsBehavior$Companion;", "", "<init>", "()V", "fromString", "Lcom/braze/enums/DelayedInitializationAnalyticsBehavior;", "behavior", "", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromString$lambda$1(String str) {
            return "No DelayedInitializationAnalyticsBehavior with value " + str + ". Defaulting to QUEUE";
        }

        public final DelayedInitializationAnalyticsBehavior fromString(final String behavior) {
            if (behavior == null) {
                return DelayedInitializationAnalyticsBehavior.QUEUE;
            }
            Locale US = Locale.US;
            C4448t.e(US, "US");
            String upperCase = behavior.toUpperCase(US);
            C4448t.e(upperCase, "toUpperCase(...)");
            Iterator<DelayedInitializationAnalyticsBehavior> it = DelayedInitializationAnalyticsBehavior.getEntries().iterator();
            DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior = null;
            boolean z10 = false;
            DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z10) {
                        break;
                    }
                    delayedInitializationAnalyticsBehavior = delayedInitializationAnalyticsBehavior2;
                    break;
                }
                DelayedInitializationAnalyticsBehavior next = it.next();
                if (C4448t.a(next.getValue(), upperCase)) {
                    if (z10) {
                        break;
                    }
                    z10 = true;
                    delayedInitializationAnalyticsBehavior2 = next;
                }
            }
            DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior3 = delayedInitializationAnalyticsBehavior;
            if (delayedInitializationAnalyticsBehavior3 != null) {
                return delayedInitializationAnalyticsBehavior3;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: G2.c
                @Override // Ka.a
                public final Object invoke() {
                    return DelayedInitializationAnalyticsBehavior.Companion.fromString$lambda$1(behavior);
                }
            }, 6, (Object) null);
            return DelayedInitializationAnalyticsBehavior.QUEUE;
        }

        private Companion() {
        }
    }

    DelayedInitializationAnalyticsBehavior(String str) {
        this.value = str;
    }

    public static Ea.a<DelayedInitializationAnalyticsBehavior> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
