package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.ticketsandpasses.AdmissionComponentsComparator;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Component;
import com.disney.wdpro.ticketsandpasses.ui.databinding.IncludeAdmissionViewBinding;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.AdmissionItemView;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.ticketsandpasses.utils.ViewExtensionsKt;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 G2\u00020\u0001:\u0001GBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018Jw\u0010$\u001a\u00020\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010\u0018J\u001f\u0010)\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u0019*\u00020'2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\u00020\u001b*\u00020'H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0010H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u0019H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b9\u0010\u0018J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/AdmissionDelegate;", "Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/TicketsAndPassesViewDelegate;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parentView", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "isWdw", "<init>", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/analytics/k;Z)V", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "entitlement", "", "createAdmissionView", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)V", "", "imageUrl", "Ljava/util/Date;", "arrivalDate", "parkLabel", "isExpired", "isRedeemed", "expiredDateString", "expiredDateIcon", "redeemedDateString", "redeemedDateIcon", "addAdmissionView", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "buildAdmissionCta", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;", "component", "buildParkLabel", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;)Ljava/lang/String;", "getStatus", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;Ljava/util/Date;)Ljava/lang/String;", "isThemePark", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)Z", "isMissedDate", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;)Z", "getArrivalDate", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;)Ljava/util/Date;", "isSpanishSupportEnabled", "()Z", "status", "expected", "isStatus", "(Ljava/lang/String;Ljava/lang/String;)Z", "update", "Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/TicketsAndPassesViewDelegate$DelegateType;", "getType", "()Lcom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/TicketsAndPassesViewDelegate$DelegateType;", "Landroid/view/ViewGroup;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/analytics/k;", "Z", "Lcom/disney/wdpro/ticketsandpasses/ui/databinding/IncludeAdmissionViewBinding;", "binding", "Lcom/disney/wdpro/ticketsandpasses/ui/databinding/IncludeAdmissionViewBinding;", "Companion", "tickets-and-passes-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nAdmissionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdmissionDelegate.kt\ncom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/AdmissionDelegate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,317:1\n1761#2,3:318\n1869#2,2:321\n1563#2:323\n1634#2,3:324\n1563#2:327\n1634#2,3:328\n*S KotlinDebug\n*F\n+ 1 AdmissionDelegate.kt\ncom/disney/wdpro/ticketsandpasses/ui/fragments/delegates/AdmissionDelegate\n*L\n112#1:318,3\n129#1:321,2\n196#1:323\n196#1:324,3\n200#1:327\n200#1:328,3\n*E\n"})
public final class AdmissionDelegate implements TicketsAndPassesViewDelegate {

    @NotNull
    private static final String END_DATE_KEYWORD = "[endDate]";

    @NotNull
    private static final String EXPIRED_ADMISSION_STATUS = "EXPIRED";

    @NotNull
    private static final String MIN_APP_VERSION_FOR_SPANISH_SUPPORT = "minAppVersionForSpanishSupport";

    @NotNull
    private static final String NEW_ADMISSION_STATUS = "NEW";

    @NotNull
    private static final String PARK_NAME_KEYWORD = "[parkName]";

    @NotNull
    private static final String REDEEMED_ADMISSION_STATUS = "REDEEMED";

    @NotNull
    private static final String TEP3_MIN_APP_VERSION = "minAppVersionForTEP3";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final IncludeAdmissionViewBinding binding;

    @NotNull
    private final CouchbaseResourceManager couchbaseResourceManager;
    private final boolean isWdw;

    @NotNull
    private final ViewGroup parentView;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final x time;

    @NotNull
    private static final List<String> genericCtaContent = CollectionsKt.listOf(new String[]{"alertIcon", "withoutEndDateMessage", "withoutEndDateLinkText", "linkUrl"});

    @NotNull
    private static final List<String> datedCtaContent = CollectionsKt.listOf(new String[]{"alertIcon", "withEndDateMessage", "withEndDateLinkText", "linkUrl"});

    public AdmissionDelegate(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup, @NotNull x xVar, @NotNull CouchbaseResourceManager couchbaseResourceManager, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull k kVar, boolean z) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Intrinsics.checkNotNullParameter(viewGroup, "parentView");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.parentView = viewGroup;
        this.time = xVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.analyticsHelper = kVar;
        this.isWdw = z;
        IncludeAdmissionViewBinding includeAdmissionViewBindingInflate = IncludeAdmissionViewBinding.inflate(layoutInflater, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(includeAdmissionViewBindingInflate, "inflate(...)");
        this.binding = includeAdmissionViewBindingInflate;
        viewGroup.addView(includeAdmissionViewBindingInflate.getRoot());
    }

    private final void addAdmissionView(String imageUrl, Date arrivalDate, String parkLabel, boolean isExpired, boolean isRedeemed, String expiredDateString, String expiredDateIcon, String redeemedDateString, String redeemedDateIcon) {
        Context context = this.parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AdmissionItemView admissionItemView = new AdmissionItemView(context, null, 0, 6, null);
        admissionItemView.setData(imageUrl, arrivalDate, parkLabel, isRedeemed, isExpired, redeemedDateString, redeemedDateIcon, expiredDateString, expiredDateIcon, this.time);
        this.binding.admissionContainer.addView(admissionItemView);
    }

    static /* synthetic */ void addAdmissionView$default(AdmissionDelegate admissionDelegate, String str, Date date, String str2, boolean z, boolean z2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            date = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            str5 = null;
        }
        if ((i & 256) != 0) {
            str6 = null;
        }
        admissionDelegate.addAdmissionView(str, date, str2, z, z2, str3, str4, str5, str6);
    }

    private final void buildAdmissionCta(final Entitlement entitlement) {
        ArrayList arrayList;
        Intrinsics.checkNotNull(entitlement, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement");
        TicketEntitlement ticketEntitlement = (TicketEntitlement) entitlement;
        String dateString = TicketsAndPassesDateUtils.formatDateString(ticketEntitlement.getFuseWindowEndDate(), "MM/dd/yyyy", "MMM d", isSpanishSupportEnabled());
        if (dateString == null || dateString.length() == 0) {
            List<String> list = genericCtaContent;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
                String id = ticketEntitlement.getCategory().getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                arrayList.add(couchbaseResourceManager.getAdmissionCtaContent(id, str));
            }
        } else {
            List<String> list2 = datedCtaContent;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (String str2 : list2) {
                CouchbaseResourceManager couchbaseResourceManager2 = this.couchbaseResourceManager;
                String id2 = ticketEntitlement.getCategory().getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                arrayList.add(couchbaseResourceManager2.getAdmissionCtaContent(id2, str2));
            }
        }
        String str3 = (String) arrayList.get(0);
        String str4 = (String) arrayList.get(1);
        String str5 = (String) arrayList.get(2);
        final String str6 = (String) arrayList.get(3);
        Intrinsics.checkNotNull(dateString);
        String strNormalizeNonBreakingSpacesToSpace = TicketsAndPassesStringUtils.normalizeNonBreakingSpacesToSpace(StringsKt.replace$default(str4, END_DATE_KEYWORD, dateString, false, 4, (Object) null));
        String str7 = strNormalizeNonBreakingSpacesToSpace == null ? "" : strNormalizeNonBreakingSpacesToSpace;
        String strNormalizeNonBreakingSpacesToSpace2 = TicketsAndPassesStringUtils.normalizeNonBreakingSpacesToSpace(str5);
        String str8 = strNormalizeNonBreakingSpacesToSpace2 == null ? "" : strNormalizeNonBreakingSpacesToSpace2;
        int iIndexOf$default = StringsKt.indexOf$default(str7, str8, 0, false, 6, (Object) null);
        int length = str8.length() + iIndexOf$default;
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.AdmissionDelegate$buildAdmissionCta$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View textView) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                if (URLUtil.isValidUrl(str6) || TicketsAndPassesStringUtils.isDeepLinkValid(str6)) {
                    this.analyticsHelper.b("DLR_TicketsPasses_Landing_ChangeTkt_text", TicketsAndPassesAnalyticsUtils.getActionCtaAnalyticsContextData(this.analyticsHelper, entitlement));
                    this.binding.admissionCtaLayout.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str6)));
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setFakeBoldText(true);
                textPaint.setColor(androidx.core.content.a.getColor(this.binding.admissionCtaLayout.getContext(), R.color.hyperion_blue_700));
            }
        };
        SpannableString spannableString = new SpannableString(str7);
        spannableString.setSpan(clickableSpan, iIndexOf$default, length, 33);
        IncludeAdmissionViewBinding includeAdmissionViewBinding = this.binding;
        LinearLayout linearLayout = includeAdmissionViewBinding.admissionCtaLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "admissionCtaLayout");
        ViewExtensionsKt.visible(linearLayout);
        includeAdmissionViewBinding.admissionCtaIcon.setText(p.c(str3, (String) null, 1, (Object) null));
        includeAdmissionViewBinding.admissionCtaDescription.setText(spannableString);
        includeAdmissionViewBinding.admissionCtaDescription.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String buildParkLabel(Entitlement entitlement, Component component) throws NoWhenBranchMatchedException {
        CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
        String facilityId = component.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        String admissionParkName = couchbaseResourceManager.getAdmissionParkName(facilityId);
        CouchbaseResourceManager couchbaseResourceManager2 = this.couchbaseResourceManager;
        String id = entitlement.getCategory().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String admissionString = couchbaseResourceManager2.getAdmissionString(id, "startingAt");
        boolean z = entitlement.isParkHopper() && admissionString.length() > 0 && admissionParkName.length() > 0;
        if (z) {
            return StringsKt.replace$default(admissionString, PARK_NAME_KEYWORD, admissionParkName, false, 4, (Object) null);
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return admissionParkName;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void createAdmissionView(Entitlement entitlement) throws NoWhenBranchMatchedException {
        boolean z;
        AdmissionDelegate admissionDelegate = this;
        List components = entitlement.getComponents();
        boolean zAreEqual = Intrinsics.areEqual(entitlement.getCategory().getId(), "SpecialEvent");
        Intrinsics.checkNotNull(components);
        List<Component> list = components;
        boolean z2 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Component component = (Component) it.next();
                Intrinsics.checkNotNull(component);
                if (admissionDelegate.isMissedDate(component)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        boolean zIsThemePark = isThemePark(entitlement);
        if (components.isEmpty() && zAreEqual) {
            x xVar = admissionDelegate.time;
            Intrinsics.checkNotNull(entitlement, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement");
            addAdmissionView$default(admissionDelegate, null, TicketsAndPassesDateUtils.getDate(xVar, ((TicketEntitlement) entitlement).getValidStartDate(), "MM/dd/yyyy"), null, false, false, null, null, null, null, 509, null);
            LinearLayout linearLayout = admissionDelegate.binding.admissionCtaLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "admissionCtaLayout");
            ViewExtensionsKt.gone(linearLayout);
            return;
        }
        if (z && zIsThemePark) {
            z2 = true;
        }
        if (z2) {
            buildAdmissionCta(entitlement);
        } else {
            if (z2) {
                throw new NoWhenBranchMatchedException();
            }
            LinearLayout linearLayout2 = admissionDelegate.binding.admissionCtaLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "admissionCtaLayout");
            ViewExtensionsKt.gone(linearLayout2);
        }
        CollectionsKt.sortWith(components, new AdmissionComponentsComparator(admissionDelegate.time));
        for (Component component2 : list) {
            Date date = TicketsAndPassesDateUtils.getDate(admissionDelegate.time, component2.getValidStartDate(), "yyyy-MM-dd");
            Intrinsics.checkNotNull(component2);
            String strBuildParkLabel = admissionDelegate.buildParkLabel(entitlement, component2);
            CouchbaseResourceManager couchbaseResourceManager = admissionDelegate.couchbaseResourceManager;
            String facilityId = component2.getFacilityId();
            Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
            String admissionImageUrl = couchbaseResourceManager.getAdmissionImageUrl(facilityId);
            String status = admissionDelegate.getStatus(component2, date);
            boolean zIsStatus = admissionDelegate.isStatus(status, EXPIRED_ADMISSION_STATUS);
            boolean zIsStatus2 = admissionDelegate.isStatus(status, REDEEMED_ADMISSION_STATUS);
            CouchbaseResourceManager couchbaseResourceManager2 = admissionDelegate.couchbaseResourceManager;
            String id = entitlement.getCategory().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String admissionString = couchbaseResourceManager2.getAdmissionString(id, "missedDateLabel");
            CouchbaseResourceManager couchbaseResourceManager3 = admissionDelegate.couchbaseResourceManager;
            String id2 = entitlement.getCategory().getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            String admissionString2 = couchbaseResourceManager3.getAdmissionString(id2, "missedDateIcon");
            CouchbaseResourceManager couchbaseResourceManager4 = admissionDelegate.couchbaseResourceManager;
            String id3 = entitlement.getCategory().getId();
            Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
            String admissionString3 = couchbaseResourceManager4.getAdmissionString(id3, "usedDateLabel");
            CouchbaseResourceManager couchbaseResourceManager5 = admissionDelegate.couchbaseResourceManager;
            String id4 = entitlement.getCategory().getId();
            Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
            String admissionString4 = couchbaseResourceManager5.getAdmissionString(id4, "usedDateIcon");
            if (zIsThemePark) {
                admissionDelegate.addAdmissionView(admissionImageUrl, date, strBuildParkLabel, zIsStatus, zIsStatus2, admissionString, admissionString2, admissionString3, admissionString4);
            } else {
                addAdmissionView$default(this, admissionImageUrl, date, strBuildParkLabel, false, false, null, null, null, null, 504, null);
            }
            admissionDelegate = this;
        }
    }

    private final Date getArrivalDate(Component component) {
        Date date = TicketsAndPassesDateUtils.getDate(this.time, component.getValidStartDate(), "yyyy-MM-dd");
        Intrinsics.checkNotNullExpressionValue(date, "getDate(...)");
        return date;
    }

    private final String getStatus(Component component, Date date) {
        Integer useCount;
        Integer useCount2;
        if (date == null || this.time.w().compareTo(date) <= 0 || (useCount2 = component.getUseCount()) == null || useCount2.intValue() != 0) {
            return (date == null || this.time.w().compareTo(date) <= 0 || (useCount = component.getUseCount()) == null || useCount.intValue() != 1) ? NEW_ADMISSION_STATUS : REDEEMED_ADMISSION_STATUS;
        }
        return EXPIRED_ADMISSION_STATUS;
    }

    static /* synthetic */ String getStatus$default(AdmissionDelegate admissionDelegate, Component component, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = null;
        }
        return admissionDelegate.getStatus(component, date);
    }

    private final boolean isMissedDate(Component component) {
        return isStatus(getStatus(component, getArrivalDate(component)), EXPIRED_ADMISSION_STATUS);
    }

    private final boolean isSpanishSupportEnabled() {
        return this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, MIN_APP_VERSION_FOR_SPANISH_SUPPORT), false);
    }

    private final boolean isStatus(String status, String expected) {
        return StringsKt.equals(status, expected, true);
    }

    private final boolean isThemePark(Entitlement entitlement) {
        return (entitlement instanceof TicketEntitlement) && Intrinsics.areEqual(((TicketEntitlement) entitlement).getCategory().getId(), ChangeTicketDelegate.THEME_PARK_ENTITLEMENT_TYPE);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    @NotNull
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.ADMISSION;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(@NotNull Entitlement entitlement) throws NoWhenBranchMatchedException {
        String admissionString;
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        boolean zB = this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, TEP3_MIN_APP_VERSION), false);
        if (this.isWdw || !zB || !entitlement.isBundle()) {
            LinearLayout root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtensionsKt.gone(root);
            return;
        }
        IncludeAdmissionViewBinding includeAdmissionViewBinding = this.binding;
        includeAdmissionViewBinding.admissionContainer.removeAllViews();
        LinearLayout root2 = includeAdmissionViewBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtensionsKt.visible(root2);
        List components = entitlement.getComponents();
        int size = components != null ? components.size() : 0;
        CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
        String id = entitlement.getCategory().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String admissionString2 = couchbaseResourceManager.getAdmissionString(id, "noAdmissions");
        if (size <= 1) {
            CouchbaseResourceManager couchbaseResourceManager2 = this.couchbaseResourceManager;
            String id2 = entitlement.getCategory().getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            admissionString = couchbaseResourceManager2.getAdmissionString(id2, "singleAdmissionHeader");
        } else {
            CouchbaseResourceManager couchbaseResourceManager3 = this.couchbaseResourceManager;
            String id3 = entitlement.getCategory().getId();
            Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
            admissionString = couchbaseResourceManager3.getAdmissionString(id3, "multipleAdmissionsHeader");
        }
        if (admissionString.length() == 0) {
            LinearLayout root3 = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            ViewExtensionsKt.gone(root3);
            return;
        }
        this.binding.admissionHeader.setText(admissionString);
        if (size != 0) {
            TextView textView = this.binding.noAdmissionMessage;
            Intrinsics.checkNotNullExpressionValue(textView, "noAdmissionMessage");
            ViewExtensionsKt.gone(textView);
            createAdmissionView(entitlement);
            return;
        }
        LinearLayout linearLayout = this.binding.admissionCtaLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "admissionCtaLayout");
        ViewExtensionsKt.gone(linearLayout);
        TextView textView2 = this.binding.noAdmissionMessage;
        Intrinsics.checkNotNull(textView2);
        ViewExtensionsKt.visible(textView2);
        textView2.setText(admissionString2);
        Intrinsics.checkNotNull(textView2);
    }
}
