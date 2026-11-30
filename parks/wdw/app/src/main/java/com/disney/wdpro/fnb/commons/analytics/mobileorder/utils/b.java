package com.disney.wdpro.fnb.commons.analytics.mobileorder.utils;

import aq.AnalyticsDiscount;
import aq.AnalyticsDiscountSummary;
import aq.AnalyticsPayment;
import aq.AnalyticsProduct;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;
import yo0.g;
import yo0.h;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001MB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\b*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J]\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0016j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u00172\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0016j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0015J\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b \u0010\u0015JD\u0010*\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2'\b\u0002\u0010)\u001a!\u0012\u0017\u0012\u00150%R\u00020\u0000¢\u0006\f\b&\u0012\b\b\u0013\u0012\u0004\b\b('\u0012\u0004\u0012\u00020(0$¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J'\u00103\u001a\u0004\u0018\u00010\b2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0!2\u0006\u00102\u001a\u00020\b¢\u0006\u0004\b3\u00104J\u001b\u00107\u001a\u00020\b2\f\u00106\u001a\b\u0012\u0004\u0012\u0002050!¢\u0006\u0004\b7\u00108J+\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\b09j\b\u0012\u0004\u0012\u00020\b`:2\f\u00106\u001a\b\u0012\u0004\u0012\u0002050!¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u000b¢\u0006\u0004\b>\u0010?J\u001d\u0010B\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u000b¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u000b¢\u0006\u0004\bD\u0010?J\u001b\u0010G\u001a\u00020\b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0!¢\u0006\u0004\bG\u00108J\u0015\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010L¨\u0006N"}, d2 = {"Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "", "Lzp/c;", "parkContextService", "<init>", "(Lzp/c;)V", "Laq/c$a;", "paymentStatus", "", "p", "(Laq/c$a;)Ljava/lang/String;", "Lyo0/g;", "otherTime", "", "o", "(Lyo0/g;)J", "", "q", "(I)Ljava/lang/String;", "name", "r", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "values", "", "exceptionKeys", "t", "(Ljava/util/HashMap;Ljava/util/Set;)Ljava/util/HashMap;", "oneSourceId", "v", "value", "s", "", "Laq/d;", "products", "Lkotlin/Function1;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b$a;", "Lkotlin/ParameterName;", "builder", "", "modifyBuilder", "b", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "", "showCurrencySymbol", "g", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;Z)Ljava/lang/String;", "items", "delimiter", "m", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Laq/c;", "payments", "l", "(Ljava/util/List;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "k", "(Ljava/util/List;)Ljava/util/ArrayList;", "time", "f", "(Lyo0/g;)Ljava/lang/String;", "time1", "time2", "n", "(Lyo0/g;Lyo0/g;)J", "e", "Laq/a;", "discounts", "j", "Laq/b;", "discountSummary", "i", "(Laq/b;)Ljava/lang/String;", "Lzp/c;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/AnalyticsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n1#2:385\n1#2:400\n216#3,2:386\n1869#4,2:388\n1617#4,9:390\n1869#4:399\n1870#4:401\n1626#4:402\n1869#4,2:403\n1869#4,2:405\n1878#4,3:407\n1869#4,2:410\n*S KotlinDebug\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/AnalyticsUtils\n*L\n111#1:400\n46#1:386,2\n78#1:388,2\n111#1:390,9\n111#1:399\n111#1:401\n111#1:402\n123#1:403,2\n157#1:405,2\n166#1:407,3\n228#1:410,2\n*E\n"})
public final class b {
    public static final int $stable = 8;

    @NotNull
    private final zp.c parkContextService;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b$a;", "", "Laq/d;", "product", "<init>", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;Laq/d;)V", "", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "g", "", "l", "()V", "h", "m", "a", "confirmationNumber", "i", "(Ljava/lang/String;)V", "Lyo0/g;", "bookingWindowStartTime", "j", "(Lyo0/g;)V", "", "Laq/c;", "payments", "k", "(Ljava/util/List;)V", "Laq/d;", "", "eVars", "Ljava/util/Map;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a {

        @NotNull
        private Map<String, String> eVars;

        @NotNull
        private final AnalyticsProduct product;
        final /* synthetic */ b this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0005a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnalyticsProduct.a.values().length];
                try {
                    iArr[AnalyticsProduct.a.Regular.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnalyticsProduct.a.Featured.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnalyticsProduct.a.RequiredAddOn.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnalyticsProduct.a.CustomAddOn.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnalyticsProduct.a.InlineUpsell.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AnalyticsProduct.a.CartUpsell.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public a(@NotNull b bVar, AnalyticsProduct analyticsProduct) {
            Intrinsics.checkNotNullParameter(analyticsProduct, "product");
            this.this$0 = bVar;
            this.product = analyticsProduct;
            this.eVars = new HashMap();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final String b() throws NoWhenBranchMatchedException {
            l();
            h();
            m();
            if (this.eVars.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : this.eVars.entrySet()) {
                arrayList.add(entry.getKey() + "=" + entry.getValue());
            }
            return this.this$0.m(CollectionsKt.sorted(arrayList), "|");
        }

        private final String c() {
            return "pre";
        }

        private final String d() {
            return g();
        }

        private final String e() {
            return String.valueOf(this.product.getQuantity());
        }

        private final String f() {
            return this.product.getUuid();
        }

        private final String g() {
            return this.this$0.g(this.product.getUnitPrice().d(this.product.getQuantity()), false);
        }

        private final void h() {
            Boolean hasAlcohol = this.product.getHasAlcohol();
            if (hasAlcohol == null) {
                this.eVars.remove("eVar37");
            } else if (hasAlcohol.booleanValue()) {
                this.eVars.put("eVar37", "Alcohol");
            } else {
                this.eVars.put("eVar37", "NonAlcohol");
            }
        }

        private final void l() {
            String parentUuid = this.product.getParentUuid();
            if (parentUuid != null) {
                this.eVars.put("eVar36", parentUuid);
            } else {
                this.eVars.remove("eVar36");
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void m() throws NoWhenBranchMatchedException {
            String str;
            switch (C0005a.$EnumSwitchMapping$0[this.product.getType().ordinal()]) {
                case 1:
                    str = "Regular";
                    break;
                case 2:
                    str = "Featured";
                    break;
                case 3:
                    str = "RequiredAddOn";
                    break;
                case 4:
                    str = "CustomAddOn";
                    break;
                case AgentLog.DEBUG /* 5 */:
                    str = "InlineUpsell";
                    break;
                case 6:
                    str = "CartUpsell";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            this.eVars.put("eVar67", str);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final String a() throws NoWhenBranchMatchedException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c());
            arrayList.add(f());
            arrayList.add(e());
            arrayList.add(d());
            String str = ((Object) CollectionsKt.joinToString$default(arrayList, Constants.SEMICOLON_STRING, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) + Constants.SEMICOLON_STRING;
            String strB = b();
            if (strB == null) {
                return str;
            }
            return ((Object) str) + Constants.SEMICOLON_STRING + strB;
        }

        public final void i(@NotNull String confirmationNumber) {
            Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
            this.eVars.put("eVar15", confirmationNumber);
        }

        public final void j(@NotNull g bookingWindowStartTime) {
            Intrinsics.checkNotNullParameter(bookingWindowStartTime, "bookingWindowStartTime");
            this.eVars.put("eVar17", this.this$0.f(bookingWindowStartTime));
        }

        public final void k(@NotNull List<AnalyticsPayment> payments) {
            Intrinsics.checkNotNullParameter(payments, "payments");
            this.eVars.put("eVar20", this.this$0.l(payments));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0006b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnalyticsPayment.a.values().length];
            try {
                iArr[AnalyticsPayment.a.New.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnalyticsPayment.a.Stored.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public b(@NotNull zp.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "parkContextService");
        this.parkContextService = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String c(b bVar, List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.a
                public final Object invoke(Object obj2) {
                    return b.d((b.a) obj2);
                }
            };
        }
        return bVar.b(list, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String h(b bVar, Currency currency, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return bVar.g(currency, z);
    }

    private final long o(g otherTime) {
        Date time = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return n(zp.b.a(time), otherTime);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String p(AnalyticsPayment.a paymentStatus) throws NoWhenBranchMatchedException {
        int i = C0006b.$EnumSwitchMapping$0[paymentStatus.ordinal()];
        if (i == 1) {
            return "new";
        }
        if (i == 2) {
            return "stored";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String q(int i) {
        return String.valueOf(i / 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HashMap u(b bVar, HashMap map, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = SetsKt.emptySet();
        }
        return bVar.t(map, set);
    }

    @NotNull
    public final String b(@NotNull List<AnalyticsProduct> products, @NotNull Function1<? super a, Unit> modifyBuilder) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(modifyBuilder, "modifyBuilder");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            a aVar = new a(this, (AnalyticsProduct) it.next());
            modifyBuilder.invoke(aVar);
            arrayList.add(aVar.a());
        }
        return CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final String e(@NotNull g time) {
        Intrinsics.checkNotNullParameter(time, "time");
        String str = DateTimeFormatter.ofPattern("h:mm a").format(yo0.a.a(time).atZone(yo0.a.b(this.parkContextService.timeZone())));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String f(@NotNull g time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return String.valueOf(o(time));
    }

    @NotNull
    public final String g(@NotNull Currency value, boolean showCurrencySymbol) {
        Intrinsics.checkNotNullParameter(value, "value");
        String strValueOf = String.valueOf(value.c());
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strValueOf, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            strValueOf = strValueOf + ".00";
        } else if (strValueOf.length() - iIndexOf$default == 1) {
            strValueOf = strValueOf + "00";
        } else if (strValueOf.length() - iIndexOf$default == 2) {
            strValueOf = strValueOf + "0";
        }
        if (!showCurrencySymbol) {
            return strValueOf;
        }
        return "$" + strValueOf;
    }

    @NotNull
    public final String i(@NotNull AnalyticsDiscountSummary discountSummary) {
        Intrinsics.checkNotNullParameter(discountSummary, "discountSummary");
        ArrayList arrayList = new ArrayList();
        int cents = (discountSummary.getTotal().getCents() - discountSummary.getTax().getCents()) + discountSummary.getDiscountedTotal().a().getCents();
        int cents2 = discountSummary.getTotal().getCents() - discountSummary.getTax().getCents();
        double cents3 = ((double) (discountSummary.getDiscountedTotal().a().getCents() * 100)) / ((double) cents);
        arrayList.add(String.valueOf(discountSummary.getNumberOfDiscounts()));
        arrayList.add(q(cents));
        arrayList.add(q(cents2));
        arrayList.add(q(discountSummary.getDiscountedTotal().a().getCents()));
        arrayList.add(((int) cents3) + "%");
        return CollectionsKt.joinToString$default(arrayList, ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final String j(@NotNull List<AnalyticsDiscount> discounts) {
        Intrinsics.checkNotNullParameter(discounts, "discounts");
        ArrayList arrayList = new ArrayList();
        for (AnalyticsDiscount analyticsDiscount : discounts) {
            String upperCase = analyticsDiscount.getPromoCodeOrId().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            arrayList.add(upperCase + ":" + h(this, analyticsDiscount.getAmount().a(), false, 2, null));
        }
        return CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final ArrayList<String> k(@NotNull List<AnalyticsPayment> payments) {
        String str;
        Intrinsics.checkNotNullParameter(payments, "payments");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new Integer[]{0, 0, 0, 0});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = new ArrayList<>();
        for (AnalyticsPayment analyticsPayment : payments) {
            AnalyticsPayment.b type = analyticsPayment.getType();
            AnalyticsPayment.b bVar = AnalyticsPayment.b.GC;
            if (type == bVar && analyticsPayment.getStatus() == AnalyticsPayment.a.Stored) {
                Object obj = arrayListArrayListOf.get(0);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                arrayListArrayListOf.set(0, Integer.valueOf(((Number) obj).intValue() + 1));
            } else if (analyticsPayment.getType() == bVar && analyticsPayment.getStatus() == AnalyticsPayment.a.New) {
                Object obj2 = arrayListArrayListOf.get(1);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                arrayListArrayListOf.set(1, Integer.valueOf(((Number) obj2).intValue() + 1));
            } else {
                AnalyticsPayment.b type2 = analyticsPayment.getType();
                AnalyticsPayment.b bVar2 = AnalyticsPayment.b.RC;
                if (type2 == bVar2 && analyticsPayment.getStatus() == AnalyticsPayment.a.Stored) {
                    Object obj3 = arrayListArrayListOf.get(2);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    arrayListArrayListOf.set(2, Integer.valueOf(((Number) obj3).intValue() + 1));
                } else if (analyticsPayment.getType() == bVar2 && analyticsPayment.getStatus() == AnalyticsPayment.a.New) {
                    Object obj4 = arrayListArrayListOf.get(3);
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    arrayListArrayListOf.set(3, Integer.valueOf(((Number) obj4).intValue() + 1));
                }
            }
        }
        int i = 0;
        for (Object obj5 : arrayListArrayListOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((Number) obj5).intValue() > 0) {
                if (i == 0) {
                    arrayList.add(arrayListArrayListOf.get(0) + "GC_Stored");
                } else if (i == 1) {
                    arrayList.add(arrayListArrayListOf.get(1) + "GC_New");
                } else if (i == 2) {
                    arrayList2.add(arrayListArrayListOf.get(2) + "RC_Stored");
                } else if (i == 3) {
                    arrayList2.add(arrayListArrayListOf.get(3) + "RC_New");
                }
            }
            i = i2;
        }
        int iIntValue = ((Number) arrayListArrayListOf.get(0)).intValue();
        Object obj6 = arrayListArrayListOf.get(1);
        Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
        int iIntValue2 = iIntValue + ((Number) obj6).intValue();
        if (iIntValue2 > 0) {
            str = "get(...)";
            arrayList3.add(iIntValue2 + ComposeSessionReplayConstants.CacheKeys.SEPARATOR + CollectionsKt.joinToString$default(arrayList, "-", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } else {
            str = "get(...)";
        }
        int iIntValue3 = ((Number) arrayListArrayListOf.get(2)).intValue();
        Object obj7 = arrayListArrayListOf.get(3);
        Intrinsics.checkNotNullExpressionValue(obj7, str);
        int iIntValue4 = iIntValue3 + ((Number) obj7).intValue();
        if (iIntValue4 > 0) {
            arrayList3.add(iIntValue4 + ComposeSessionReplayConstants.CacheKeys.SEPARATOR + CollectionsKt.joinToString$default(arrayList2, "-", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        return arrayList3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String l(@NotNull List<AnalyticsPayment> payments) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(payments, "payments");
        ArrayList arrayList = new ArrayList();
        for (AnalyticsPayment analyticsPayment : payments) {
            if (analyticsPayment.getType() != AnalyticsPayment.b.GC && analyticsPayment.getType() != AnalyticsPayment.b.RC) {
                arrayList.add(analyticsPayment.getType() + ComposeSessionReplayConstants.CacheKeys.SEPARATOR + p(analyticsPayment.getStatus()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add("");
        }
        arrayList.addAll(k(payments));
        int size = 6 - arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add("");
        }
        return CollectionsKt.joinToString$default(arrayList, ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @Nullable
    public final String m(@NotNull List<String> items, @NotNull String delimiter) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        ArrayList arrayList = new ArrayList();
        for (String str : items) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        List list = CollectionsKt.toList(arrayList);
        if (list.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(list, delimiter, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final long n(@NotNull g time1, @NotNull g time2) {
        Intrinsics.checkNotNullParameter(time1, "time1");
        Intrinsics.checkNotNullParameter(time2, "time2");
        return h.b(time1, time2, yo0.d.Companion.a(), this.parkContextService.timeZone());
    }

    @NotNull
    public final String r(@NotNull String name) {
        String string;
        Intrinsics.checkNotNullParameter(name, "name");
        List listSplit$default = StringsKt.split$default((CharSequence) new Regex("[^A-Za-z0-9]").replace(name, com.disney.wdpro.family_and_friends_ui.util.Constants.WHITE_SPACE_STRING), new String[]{com.disney.wdpro.family_and_friends_ui.util.Constants.WHITE_SPACE_STRING}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        String str = "";
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                string = (String) listSplit$default.get(i);
            } else {
                string = (String) listSplit$default.get(i);
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    sb.append((Object) upperCase);
                    String strSubstring = string.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    string = sb.toString();
                }
            }
            str = str + string;
        }
        return str;
    }

    @NotNull
    public final String s(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new Regex("[^A-Za-z0-9 ]").replace(StringsKt.replace$default(value, "'", "", false, 4, (Object) null), com.disney.wdpro.family_and_friends_ui.util.Constants.WHITE_SPACE_STRING);
    }

    @NotNull
    public final HashMap<String, String> t(@NotNull HashMap<String, String> values, @NotNull Set<String> exceptionKeys) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(exceptionKeys, "exceptionKeys");
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry<String, String> entry : values.entrySet()) {
            if (exceptionKeys.contains(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            } else if (Intrinsics.areEqual(entry.getKey(), "onesourceid")) {
                map.put(entry.getKey(), v(entry.getValue()));
            } else {
                map.put(entry.getKey(), s(entry.getValue()));
            }
        }
        return map;
    }

    @NotNull
    public final String v(@NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) oneSourceId, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null));
        return str == null ? oneSourceId : str;
    }
}
