package q40;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import b50.y;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import i50.ItineraryItem;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import m60.o;
import s9.C0145e;
import w40.j;
import w40.m;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 b2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002cdB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010DR\u0016\u0010E\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010FR\u0016\u0010H\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006e"}, d2 = {"Lq40/g;", "Lq40/d;", "Lu50/c;", "", "Lg60/a;", "<init>", "()V", "Lw40/m;", "selectedItem", "", "B2", "(Lw40/m;)Ljava/lang/String;", "subtitle", "", "F2", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lq40/g$b;", "newState", "E2", "(Lq40/g$b;)V", "Ly40/a;", "dateTimeUtils", "Ly40/a;", "w2", "()Ly40/a;", "setDateTimeUtils", "(Ly40/a;)V", "Lz40/a;", "viewModel", "Lz40/a;", "A2", "()Lz40/a;", "setViewModel", "(Lz40/a;)V", "Lb50/y;", "binding$delegate", "Ly40/d;", "v2", "()Lb50/y;", "binding", "Lf60/d;", "subMenuAdapter", "Lf60/d;", "Lf60/c;", "viewPartyAdapter", "Lf60/c;", "Lf60/a;", "expeditedAccessAdapter", "Lf60/a;", "getExpeditedAccessAdapter", "()Lf60/a;", "D2", "(Lf60/a;)V", "Lf60/b;", "geniePlusFeaturesAdapter", "Lf60/b;", "Lw40/m;", NewRelicUtils.ATTRIBUTE_ITINERARY_ID, "Ljava/lang/String;", VirtualQueueConstants.PARK_ID_PARAM, "_state", "Lq40/g$b;", "Lw40/j;", "recommenderPeekViewSubMenuInputArguments", "Lw40/j;", "Lx40/e;", "recommenderThemer", "Lx40/e;", "y2", "()Lx40/e;", "setRecommenderThemer", "(Lx40/e;)V", "Lk40/d;", "subMenuAnalytics", "Lk40/d;", "z2", "()Lk40/d;", "setSubMenuAnalytics", "(Lk40/d;)V", "Lh40/b;", "gpPurchaseReminderCardContentRepository", "Lh40/b;", "x2", "()Lh40/b;", "setGpPurchaseReminderCardContentRepository$recommender_lib_release", "(Lh40/b;)V", "Companion", "b", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewSubMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewSubMenuFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,920:1\n1#2:921\n327#3,4:922\n774#4:926\n865#4,2:927\n774#4:929\n865#4,2:930\n1563#4:932\n1634#4,3:933\n1563#4:936\n1634#4,3:937\n1563#4:940\n1634#4,2:941\n1563#4:943\n1634#4,3:944\n1563#4:947\n1634#4,3:948\n1636#4:951\n*S KotlinDebug\n*F\n+ 1 PeekViewSubMenuFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment\n*L\n612#1:922,4\n631#1:926\n631#1:927,2\n632#1:929\n632#1:930,2\n742#1:932\n742#1:933,3\n745#1:936\n745#1:937,3\n827#1:940\n827#1:941,2\n828#1:943\n828#1:944,3\n829#1:947\n829#1:948,3\n827#1:951\n*E\n"})
public final class g extends q40.d implements u50.c, g60.a {

    @Inject
    public s9.a dateTimeUtils;
    public f60.a expeditedAccessAdapter;
    private f60.b geniePlusFeaturesAdapter;
    private String parkId;
    private j recommenderPeekViewSubMenuInputArguments;
    private m selectedItem;
    private f60.d subMenuAdapter;
    public z40.a viewModel;
    private f60.c viewPartyAdapter;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(g.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, d.INSTANCE);
    private String itineraryId = "";
    private b _state = b.Normal;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lq40/g$b;", "", "<init>", "(Ljava/lang/String;I)V", "Normal", "ReadOnlyParty", "ModifyParty", "ConfirmModifyParty", "ExpeditedAccess", AnalyticsConstants.ACTION_CREATE_ACCOUNT_TERMS_CONDITIONS, "GeniePlusFeatures", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        Normal,
        ReadOnlyParty,
        ModifyParty,
        ConfirmModifyParty,
        ExpeditedAccess,
        TermsAndConditions,
        GeniePlusFeatures;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.CHANGE_RECOMMENDATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.EXPERIENCE_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.RESERVATION_DETAILS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o.MODIFY_PARTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o.REMOVE_FROM_MY_DAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[o.REMOVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[o.VIEW_PARTY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[o.VIEW_VIRTUAL_QUEUES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[o.GET_DIRECTIONS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[o.REMOVE_GENIE_REMINDER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[o.REMOVE_REMINDER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[o.CANCEL_WALKUP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[o.REDEEM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[o.VIEW_MENU.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[o.UPDATE_CHECK_IN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[o.DIGITAL_KEY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[o.START_CHECK_IN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[o.EDIT_MUST_DOS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[o.CHANGE_GUESTS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[o.MARK_RECOMMENDATION_COMPLETE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[o.MODIFY_PLAN.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[o.PARTY_SECTION.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[o.AUDIO_TALES.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[o.PHOTO_PASS_PHOTOS.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[o.PHOTO_ACCESS.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[o.AUGMENTED_REALITY.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[o.PHOTO_PASS_LENSES.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[o.SHOW_PARTY.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[o.MODIFY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[b.ReadOnlyParty.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[b.ModifyParty.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[b.ConfirmModifyParty.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr2[b.ExpeditedAccess.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr2[b.TermsAndConditions.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr2[b.GeniePlusFeatures.ordinal()] = 7;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ItineraryItem.b.values().length];
            try {
                iArr3[ItineraryItem.b.FLEX_EA.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[ItineraryItem.b.EA.ordinal()] = 2;
            } catch (NoSuchFieldError unused38) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<View, y> {
        public static final d INSTANCE = new d();

        d() {
            super(1, y.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return y.a(view);
        }
    }

    private final String B2(m selectedItem) {
        String strD;
        Date startDate = selectedItem.getStartDate();
        if (startDate == null) {
            return null;
        }
        if (s9.b.b(getTime(), startDate) == 0) {
            s9.a aVarW2 = w2();
            long time = startDate.getTime();
            TimeZone timeZoneT = getTime().t();
            Intrinsics.checkNotNullExpressionValue(timeZoneT, "getTimeZone(...)");
            strD = aVarW2.d(time, "'Today', MMM d", timeZoneT);
        } else {
            s9.a aVarW3 = w2();
            long time2 = startDate.getTime();
            TimeZone timeZoneT2 = getTime().t();
            Intrinsics.checkNotNullExpressionValue(timeZoneT2, "getTimeZone(...)");
            strD = aVarW3.d(time2, "EEE, MMM d", timeZoneT2);
        }
        String str = String.format(strD, Arrays.copyOf(new Object[]{startDate}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C2(View view, MotionEvent motionEvent) {
        ViewParent parent;
        if (view != null && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        if (view != null) {
            view.onTouchEvent(motionEvent);
        }
        return true;
    }

    private final void F2(String subtitle) {
        v2().popupDialogActivitySubtitle.setVisibility(0);
        v2().popupDialogActivitySubtitle.setText(subtitle);
    }

    private final y v2() {
        return (y) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    public final z40.a A2() {
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void D2(f60.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.expeditedAccessAdapter = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void E2(b newState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this._state = newState;
        switch (c.$EnumSwitchMapping$1[newState.ordinal()]) {
            case 1:
                v2().submenuContent.setVisibility(0);
                v2().partyContainer.setVisibility(8);
                v2().confirmContainer.setVisibility(8);
                return;
            case 2:
                m mVar = this.selectedItem;
                if (mVar != null) {
                    mVar.getPremierBannerUIContent();
                    f60.c cVar = this.viewPartyAdapter;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPartyAdapter");
                        cVar = null;
                    }
                    cVar.L(mVar.d(), (List) A2().f1().getValue());
                    z2();
                    Intrinsics.checkNotNullExpressionValue(g.class.getSimpleName(), "getSimpleName(...)");
                    throw null;
                }
                com.google.android.material.bottomsheet.a dialog = getDialog();
                Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorS = dialog.s();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorS, "getBehavior(...)");
                bottomSheetBehaviorS.U0((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                v2().submenuContent.setVisibility(8);
                v2().partyContainer.setVisibility(0);
                v2().confirmContainer.setVisibility(8);
                return;
            case 3:
                if (this.selectedItem != null) {
                    z2();
                    Intrinsics.checkNotNullExpressionValue(g.class.getSimpleName(), "getSimpleName(...)");
                    throw null;
                }
                com.google.android.material.bottomsheet.a dialog2 = getDialog();
                Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorS2 = dialog2.s();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorS2, "getBehavior(...)");
                bottomSheetBehaviorS2.U0((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                v2().submenuContent.setVisibility(8);
                v2().partyContainer.setVisibility(0);
                v2().confirmContainer.setVisibility(8);
                return;
            case 4:
                v2().submenuContent.setVisibility(8);
                if (this.selectedItem == null) {
                    v2().partyContainer.setVisibility(0);
                    v2().confirmContainer.setVisibility(0);
                    return;
                } else {
                    z2();
                    Intrinsics.checkNotNullExpressionValue(g.class.getSimpleName(), "getSimpleName(...)");
                    throw null;
                }
            case 5:
                r rVarRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                D2(new f60.a(rVarRequireActivity));
                com.google.android.material.bottomsheet.a dialog3 = getDialog();
                Intrinsics.checkNotNull(dialog3, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorS3 = dialog3.s();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorS3, "getBehavior(...)");
                bottomSheetBehaviorS3.U0((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                TextView textView = v2().popupDialogActivityTitle;
                y2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 6:
                com.google.android.material.bottomsheet.a dialog4 = getDialog();
                Intrinsics.checkNotNull(dialog4, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorS4 = dialog4.s();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorS4, "getBehavior(...)");
                bottomSheetBehaviorS4.U0((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                y2();
                x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 7:
                r rVarRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
                this.geniePlusFeaturesAdapter = new f60.b(rVarRequireActivity2, this);
                RecyclerView recyclerView = v2().geniePlusFeaturesContent;
                f60.b bVar = this.geniePlusFeaturesAdapter;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("geniePlusFeaturesAdapter");
                    bVar = null;
                }
                recyclerView.setAdapter(bVar);
                y2();
                throw null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // q40.d
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:31:0x00f0  */
    @Override // q40.d
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        String string;
        String strJ;
        String strB2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.selectedItem = null;
        this.parkId = "";
        this.itineraryId = "";
        b bVar = b.Normal;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        linearLayoutManager.setOrientation(1);
        y2();
        this.subMenuAdapter = new f60.d(null, this);
        i iVar = new i(requireContext(), 1);
        v2().submenuContent.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView = v2().submenuContent;
        RecyclerView.h hVar = this.subMenuAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subMenuAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        v2().submenuContent.s(iVar);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(requireActivity());
        linearLayoutManager2.setOrientation(1);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        y2();
        this.viewPartyAdapter = new f60.c(rVarRequireActivity, null);
        v2().partyContainer.setLayoutManager(linearLayoutManager2);
        RecyclerView recyclerView2 = v2().partyContainer;
        f60.c cVar = this.viewPartyAdapter;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPartyAdapter");
            cVar = null;
        }
        recyclerView2.setAdapter(cVar);
        m mVar = this.selectedItem;
        if (mVar == null) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("submenu_title")) == null) {
                y2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            }
            v2().popupDialogActivityTitle.setText(string);
            y2();
            x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (mVar == null) {
            v2().spinnerAnimationView.setVisibility(8);
            v2().partyContainer.setOnTouchListener(new View.OnTouchListener() { // from class: q40.f
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return g.C2(view2, motionEvent);
                }
            });
            E2(bVar);
            return;
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("submenu_title") : null;
        TextView textView = v2().popupDialogActivityTitle;
        if (Intrinsics.areEqual(string2, "REMOVE_GENIE_REMINDER")) {
            x2();
            throw null;
        }
        String itemType = mVar.getItemType();
        if (itemType == null) {
            strJ = mVar.j();
        } else {
            if (Intrinsics.areEqual(itemType, ItineraryItem.b.BUNDLE_BANNER.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.b.BUNDLE_BANNER_PRE_ARRIVAL.getValue())) {
                mVar.getBundleBannerContent();
            } else {
                if (Intrinsics.areEqual(itemType, ItineraryItem.b.PREMIER_PASS_BANNER.getValue())) {
                    mVar.getPremierBannerUIContent();
                } else {
                    strJ = mVar.j();
                }
                if (strJ == null) {
                    strJ = mVar.j();
                }
            }
            strJ = null;
            if (strJ == null) {
                strJ = mVar.j();
            }
        }
        textView.setText(strJ);
        if ((Intrinsics.areEqual(mVar.getItemType(), ItineraryItem.b.BUNDLE_BANNER.getValue()) || Intrinsics.areEqual(mVar.getItemType(), ItineraryItem.b.PREMIER_PASS_BANNER.getValue())) && (strB2 = B2(mVar)) != null) {
            F2(strB2);
        }
        MapsKt.mapOf(TuplesKt.to("text", mVar.j()));
        TextView textView2 = v2().popupDialogActivityTitle;
        y2();
        x40.d dVar3 = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final s9.a w2() {
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    public final h40.b x2() {
        Intrinsics.throwUninitializedPropertyAccessException("gpPurchaseReminderCardContentRepository");
        return null;
    }

    public final x40.e y2() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public final k40.d z2() {
        Intrinsics.throwUninitializedPropertyAccessException("subMenuAnalytics");
        return null;
    }
}
