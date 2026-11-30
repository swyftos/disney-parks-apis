package com.disney.wdpro.opp.dine.common.view;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000e\u0011B=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/a;", "", "Lcom/disney/wdpro/opp/dine/common/view/a$a;", "icon", "", "header", "message", "retryButtonText", "Lkotlin/Function0;", "", "retryButtonAction", "<init>", "(Lcom/disney/wdpro/opp/dine/common/view/a$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/opp/dine/common/view/a$a;", "b", "()Lcom/disney/wdpro/opp/dine/common/view/a$a;", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "e", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a {
    private final String header;
    private final EnumC0013a icon;
    private final String message;
    private final Function0<Unit> retryButtonAction;
    private final String retryButtonText;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.common.view.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "WARNING", "DINNING", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0013a {
        UNKNOWN,
        WARNING,
        DINNING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0013a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/a$b;", "", "<init>", "()V", "Lkotlin/Function0;", "", "f", "()Lkotlin/jvm/functions/Function0;", "", "header", "c", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/common/view/a$b;", "message", "e", "Lcom/disney/wdpro/opp/dine/common/view/a$a;", "icon", "d", "(Lcom/disney/wdpro/opp/dine/common/view/a$a;)Lcom/disney/wdpro/opp/dine/common/view/a$b;", "Lcom/disney/wdpro/opp/dine/common/view/a;", "b", "()Lcom/disney/wdpro/opp/dine/common/view/a;", "Lcom/disney/wdpro/opp/dine/common/view/a$a;", "Ljava/lang/String;", "retryButtonText", "retryButtonAction", "Lkotlin/jvm/functions/Function0;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOppErrorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OppErrorView.kt\ncom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
    public static final class b {
        private String header;
        private String message;
        private String retryButtonText;
        private EnumC0013a icon = EnumC0013a.UNKNOWN;
        private Function0<Unit> retryButtonAction = f();

        private final Function0<Unit> f() {
            return new Function0() { // from class: zx.b
                public final Object invoke() {
                    return com.disney.wdpro.opp.dine.common.view.a.b.g();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g() {
            return Unit.INSTANCE;
        }

        public final a b() {
            return new a(this.icon, this.header, this.message, this.retryButtonText, this.retryButtonAction, null);
        }

        public final b c(String header) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.header = header;
            return this;
        }

        public final b d(EnumC0013a icon) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            return this;
        }

        public final b e(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            return this;
        }
    }

    public /* synthetic */ a(EnumC0013a enumC0013a, String str, String str2, String str3, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0013a, str, str2, str3, function0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC0013a getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final Function0<Unit> d() {
        return this.retryButtonAction;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRetryButtonText() {
        return this.retryButtonText;
    }

    private a(EnumC0013a enumC0013a, String str, String str2, String str3, Function0<Unit> function0) {
        this.icon = enumC0013a;
        this.header = str;
        this.message = str2;
        this.retryButtonText = str3;
        this.retryButtonAction = function0;
    }
}
