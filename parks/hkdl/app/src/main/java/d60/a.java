package d60;

import android.content.Context;
import com.disney.wdpro.service.business.APIConstants;
import i50.ItineraryItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m40.c;
import qm.n;
import w40.m;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019BE\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001c¨\u0006%"}, d2 = {"Ld60/a;", "Ld60/b;", "Li50/p;", "Lw40/m;", "Landroid/content/Context;", "context", "Lx40/e;", "recommenderThemer", "", "Li50/m;", APIConstants.JsonKeys.GUESTS, "Lz40/a;", "viewModel", "Lqm/n;", "crashHelper", "Lm40/c;", "entryPoint", "<init>", "(Landroid/content/Context;Lx40/e;Ljava/util/List;Lz40/a;Lqm/n;Lm40/c;)V", "itineraryItem", "", "forDashboard", "isFuturePlan", "", "itineraryCacheItems", "a", "(Li50/p;ZZLjava/util/List;)Lw40/m;", "Landroid/content/Context;", "Ljava/util/List;", "getGuests", "()Ljava/util/List;", "Lz40/a;", "Lqm/n;", "Lm40/c;", "", "vqReminderParks", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryItemAdapterTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryItemAdapterTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer\n+ 2 DateTimeUtils.kt\ncom/disney/wdpro/recommender/core/utils/DateTimeUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,4030:1\n85#2,2:4031\n85#2,2:4033\n2756#3:4035\n669#3,11:4038\n669#3,11:4049\n669#3,11:4060\n669#3,11:4071\n669#3,11:4082\n669#3,11:4093\n774#3:4104\n865#3,2:4105\n1869#3,2:4107\n774#3:4109\n865#3,2:4110\n1869#3:4112\n1869#3,2:4113\n1870#3:4115\n295#3,2:4116\n1761#3,3:4128\n1761#3,3:4131\n774#3:4134\n865#3,2:4135\n295#3,2:4137\n1878#3,3:4139\n1878#3,3:4142\n1869#3,2:4145\n1869#3,2:4147\n1869#3,2:4149\n295#3,2:4151\n1869#3:4157\n295#3,2:4158\n1870#3:4160\n1#4:4036\n1#4:4037\n3919#5:4118\n4434#5,2:4119\n11561#5:4153\n11896#5,3:4154\n536#6:4121\n521#6,6:4122\n*S KotlinDebug\n*F\n+ 1 ItineraryItemAdapterTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer\n*L\n915#1:4031,2\n927#1:4033,2\n935#1:4035\n1211#1:4038,11\n1245#1:4049,11\n1260#1:4060,11\n1279#1:4071,11\n1285#1:4082,11\n1289#1:4093,11\n1896#1:4104\n1896#1:4105,2\n1896#1:4107,2\n2009#1:4109\n2009#1:4110,2\n2009#1:4112\n2010#1:4113,2\n2009#1:4115\n2263#1:4116,2\n2949#1:4128,3\n2976#1:4131,3\n2979#1:4134\n2979#1:4135,2\n3142#1:4137,2\n3191#1:4139,3\n3218#1:4142,3\n3251#1:4145,2\n3266#1:4147,2\n3284#1:4149,2\n3433#1:4151,2\n3690#1:4157\n3691#1:4158,2\n3690#1:4160\n935#1:4036\n2277#1:4118\n2277#1:4119,2\n3688#1:4153\n3688#1:4154,3\n2855#1:4121\n2855#1:4122,6\n*E\n"})
public final class a extends b<ItineraryItem, m> {
    private final Context context;
    private final n crashHelper;
    private final c entryPoint;
    private final List<i50.m> guests;
    private final z40.a viewModel;
    private List<String> vqReminderParks;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, e eVar, List<? extends i50.m> list, z40.a aVar, n nVar, c cVar) {
        super(m.class);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "recommenderThemer");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.context = context;
        this.guests = list;
        this.viewModel = aVar;
        this.crashHelper = nVar;
        this.entryPoint = cVar;
        this.vqReminderParks = new ArrayList();
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    @Override // d60.b
    public m a(ItineraryItem itineraryItem, boolean forDashboard, boolean isFuturePlan, List<ItineraryItem> itineraryCacheItems) {
        x40.a aVar = x40.a.DashboardAllowStatusUpdates;
        throw null;
    }
}
