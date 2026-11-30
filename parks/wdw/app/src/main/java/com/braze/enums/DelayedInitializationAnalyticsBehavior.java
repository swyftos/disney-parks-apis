package com.braze.enums;

import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.support.BrazeLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/braze/enums/DelayedInitializationAnalyticsBehavior;", ResidentOffersDataFactory.EMPTY_STRING, "value", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DROP", "QUEUE", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum DelayedInitializationAnalyticsBehavior {
    DROP("DROP"),
    QUEUE("QUEUE");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/braze/enums/DelayedInitializationAnalyticsBehavior$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "fromString", "Lcom/braze/enums/DelayedInitializationAnalyticsBehavior;", "behavior", ResidentOffersDataFactory.EMPTY_STRING, "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromString$lambda$1(String str) {
            return "No DelayedInitializationAnalyticsBehavior with value " + str + ". Defaulting to QUEUE";
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final DelayedInitializationAnalyticsBehavior fromString(final String behavior) throws NoWhenBranchMatchedException {
            if (behavior == null) {
                return DelayedInitializationAnalyticsBehavior.QUEUE;
            }
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String upperCase = behavior.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            Iterator it = DelayedInitializationAnalyticsBehavior.getEntries().iterator();
            Object obj = null;
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    obj = obj2;
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((DelayedInitializationAnalyticsBehavior) next).getValue(), upperCase)) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            }
            DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior = (DelayedInitializationAnalyticsBehavior) obj;
            if (delayedInitializationAnalyticsBehavior != null) {
                return delayedInitializationAnalyticsBehavior;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: gf.b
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

    @JvmStatic
    public static final DelayedInitializationAnalyticsBehavior fromString(String str) {
        return INSTANCE.fromString(str);
    }

    public static EnumEntries<DelayedInitializationAnalyticsBehavior> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
