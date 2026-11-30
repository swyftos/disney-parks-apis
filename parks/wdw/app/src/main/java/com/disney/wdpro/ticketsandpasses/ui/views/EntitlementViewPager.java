package com.disney.wdpro.ticketsandpasses.ui.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.support.util.f0;
import com.disney.wdpro.support.util.s;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.DatedTicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TheatreTicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketOrderEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.AgeGroup;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedStartDate;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkAccessDetails;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkAccessInformation;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ChangeTicketDelegate;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.ParkHoursScheduleRepository;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.zxing.v;
import com.google.zxing.w;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Request;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes29.dex */
public class EntitlementViewPager extends ViewPager {
    private static int INVALID_DAYS_REMAINING = -1;
    private static final int MAXIMUM_DAYS_REMAINING = 365;
    private static int NO_DAYS_REMAINING = 0;
    private static int NO_USAGE = 0;
    private static int SINGLE_DAY = 1;
    private static String[] headerColorsArray;
    private androidx.viewpager.widget.a adapter;
    private boolean swipeEnabled;
    private x time;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[Entitlement.Type.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type = iArr;
            try {
                iArr[Entitlement.Type.ANNUAL_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.MAIN_ENTRANCE_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.TICKET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.DATED_THEME_TICKET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.THEATRE_TICKET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.TICKET_ORDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr2;
            try {
                iArr2[DisneyThemePark.SHDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static class BarcodeRequestHandler extends RequestHandler {
        private static final int BARCODE_MIN_HEIGHT = 1;
        private static final int BARCODE_MIN_WIDTH = 1;
        private static final String SCHEME_BARCODE = "barcode-pdf417";
        private final Map<com.google.zxing.g, Integer> hints;
        private final v pdf417Writer;

        public BarcodeRequestHandler(v vVar) {
            this.pdf417Writer = vVar;
            HashMap map = new HashMap();
            this.hints = map;
            map.put(com.google.zxing.g.MARGIN, 2);
        }

        private Bitmap generateBarcodeImage(String str) {
            Bitmap bitmapCreateBitmap = null;
            try {
                qe0.b bVarA = this.pdf417Writer.a(str, com.google.zxing.a.PDF_417, 1, 1, this.hints);
                int i = bVarA.i();
                int iM = bVarA.m();
                bitmapCreateBitmap = Bitmap.createBitmap(iM, i, Bitmap.Config.ARGB_8888);
                for (int i2 = 0; i2 < iM; i2++) {
                    for (int i3 = 0; i3 < i; i3++) {
                        bitmapCreateBitmap.setPixel(i2, i3, bVarA.f(i2, i3) ? -16777216 : -1);
                    }
                }
                return bitmapCreateBitmap;
            } catch (w e) {
                e.printStackTrace();
                return bitmapCreateBitmap;
            }
        }

        public static Uri toUri(String str) {
            return new Uri.Builder().path(str).scheme(SCHEME_BARCODE).build();
        }

        public boolean canHandleRequest(Request request) {
            return SCHEME_BARCODE.equals(request.uri.getScheme());
        }

        public RequestHandler.Result load(Request request, int i) throws IOException {
            String path = request.uri.getPath();
            if (path != null && path.charAt(0) == '/') {
                path = path.substring(1);
            }
            Bitmap bitmapGenerateBarcodeImage = generateBarcodeImage(path);
            if (bitmapGenerateBarcodeImage != null) {
                return new RequestHandler.Result(bitmapGenerateBarcodeImage, Picasso.LoadedFrom.MEMORY);
            }
            return null;
        }
    }

    private static class DatedTicketViewHolder {
        ImageView barcodeImage;
        TextView barcodeNum;
        TextView cardName;
        LinearLayout layoutTicketHeader;
        TextView ownerName;
        TextView ticketDate;

        public void clean() {
            this.layoutTicketHeader.setBackgroundColor(0);
            this.ownerName.setText((CharSequence) null);
            this.cardName.setText((CharSequence) null);
            this.ticketDate.setText((CharSequence) null);
            this.barcodeImage.setImageDrawable(null);
            this.barcodeNum.setText((CharSequence) null);
        }

        private DatedTicketViewHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class EntitlementViewPagerAdapter extends androidx.viewpager.widget.a {
        private static final int DEFAULT_FIRST_TICKET_POSITION = -1;
        private static final int LAST_FOUR_DIGITS_OF_ENTITLEMENT_ID = 4;
        private static int currentPosition;
        private TextView barcodeBelowDescription;
        private ImageView barcodeBelowPoliciesImage;
        private FrameLayout barcodeBelowPoliciesImageFrameLayout;
        private LinearLayout barcodeBelowPoliciesLayoutGroup;
        private TextView barcodeBelowPoliciesNumber;
        private TextView barcodeBelowPoliciesResortPackageText;
        private boolean barcodeBelowPoliciesViewsInitialized;
        private CouchbaseResourceManager couchbaseResourceManager;
        private DisneyThemePark disneyThemePark;
        private List<Entitlement> entitlements;
        private boolean isBarcodeBelowPoliciesRelocationEnabled;
        private boolean isBlockedPassesBarcodeEnabled;
        private boolean isEntitlementDaysClassificationEnabled;
        private boolean isFastPassEnabled;
        private boolean isTep3Enabled;
        private boolean isTicketsAndPassesBarcodeEnabled;
        private OnSeeImportantDetailsClickedListener onSeeImportantDetailsClickedListener;
        EntitlementViewPager pager;
        private ParkHoursScheduleRepository parkHoursScheduleRepository;
        private final Picasso picasso;
        private LinearLayout ticketUsagePolicyLayout;
        private x time;
        private int firstTicketIndex = -1;
        private final ArrayDeque<View> recycledViewsStack = new ArrayDeque<>();

        public EntitlementViewPagerAdapter(EntitlementViewPager entitlementViewPager, List<Entitlement> list, x xVar, Picasso picasso, DisneyThemePark disneyThemePark, boolean z, boolean z2, CouchbaseResourceManager couchbaseResourceManager, OnSeeImportantDetailsClickedListener onSeeImportantDetailsClickedListener, boolean z3, boolean z4, boolean z5, ParkHoursScheduleRepository parkHoursScheduleRepository) {
            this.entitlements = list;
            this.time = xVar;
            this.picasso = picasso;
            this.disneyThemePark = disneyThemePark;
            this.isFastPassEnabled = z;
            this.isTicketsAndPassesBarcodeEnabled = z2;
            this.pager = entitlementViewPager;
            this.couchbaseResourceManager = couchbaseResourceManager;
            this.onSeeImportantDetailsClickedListener = onSeeImportantDetailsClickedListener;
            this.isEntitlementDaysClassificationEnabled = z3;
            this.isBlockedPassesBarcodeEnabled = z4;
            this.isTep3Enabled = z5;
            this.parkHoursScheduleRepository = parkHoursScheduleRepository;
            boolean z6 = false;
            boolean z7 = disneyThemePark == DisneyThemePark.WDW;
            boolean zIsBarcodeBelowPoliciesEnabled = couchbaseResourceManager.isBarcodeBelowPoliciesEnabled();
            if (z7 && zIsBarcodeBelowPoliciesEnabled) {
                z6 = true;
            }
            this.isBarcodeBelowPoliciesRelocationEnabled = z6;
        }

        private boolean addIndividualGateUsage(Context context, boolean z, int i, LinearLayout linearLayout, List<ParkAccessDetails> list, String str) {
            linearLayout.removeAllViews();
            for (ParkAccessDetails parkAccessDetails : list) {
                if (parkAccessDetails.getDaysAllowed() > 0) {
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setGravity(17);
                    boolean z2 = false;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    TextView textView = new TextView(context);
                    androidx.core.widget.i.n(textView, R.style.TWDCFont_Light_C2_D_Bold);
                    textView.setPadding(context.getResources().getDimensionPixelSize(R.dimen.margin_xsmall), 0, context.getResources().getDimensionPixelSize(R.dimen.margin_xsmall), 0);
                    textView.setText(this.couchbaseResourceManager.getEventCodeString(parkAccessDetails.getEventCode()));
                    textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    TextView textView2 = new TextView(context);
                    androidx.core.widget.i.n(textView2, R.style.TWDCFont_Light_C2_D);
                    textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    if (parkAccessDetails.getDaysRemaining() == EntitlementViewPager.NO_DAYS_REMAINING) {
                        if (i == EntitlementViewPager.NO_USAGE) {
                            linearLayout2.setVisibility(8);
                        } else {
                            str.getClass();
                            if (str.equals("WATER PARK")) {
                                textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel"));
                            } else if (str.equals("OGA")) {
                                textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                            } else {
                                textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                            }
                        }
                        linearLayout2.addView(textView);
                        linearLayout2.addView(textView2);
                        linearLayout.addView(linearLayout2);
                        z = z2;
                    } else if (parkAccessDetails.getDaysRemaining() == EntitlementViewPager.SINGLE_DAY) {
                        str.getClass();
                        if (str.equals("WATER PARK")) {
                            textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel"));
                        } else if (str.equals("OGA")) {
                            textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                        } else {
                            textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                        }
                    } else {
                        str.getClass();
                        if (str.equals("WATER PARK")) {
                            textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace("[numDays]", String.valueOf(parkAccessDetails.getDaysRemaining())));
                        } else if (str.equals("OGA")) {
                            textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace("[numDays]", String.valueOf(parkAccessDetails.getDaysRemaining())));
                        } else {
                            textView2.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace("[numDays]", String.valueOf(parkAccessDetails.getDaysRemaining())));
                        }
                    }
                    z2 = true;
                    linearLayout2.addView(textView);
                    linearLayout2.addView(textView2);
                    linearLayout.addView(linearLayout2);
                    z = z2;
                }
            }
            return z;
        }

        private void applyBottomBarcodeDescription(boolean z) {
            TextView textView = this.barcodeBelowDescription;
            if (textView == null) {
                return;
            }
            if (!z) {
                textView.setText((CharSequence) null);
                this.barcodeBelowDescription.setVisibility(8);
                return;
            }
            String generalLabelsString = this.couchbaseResourceManager.getGeneralLabelsString("bottomBarcodeDescription");
            if (y.b(generalLabelsString) || generalLabelsString.trim().length() == 0) {
                this.barcodeBelowDescription.setText((CharSequence) null);
                this.barcodeBelowDescription.setVisibility(8);
            } else {
                this.barcodeBelowDescription.setText(generalLabelsString);
                this.barcodeBelowDescription.setVisibility(0);
            }
        }

        private void assignHeaderColor(View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, ImageView imageView, ImageView imageView2, Entitlement entitlement, int i) {
            int i2;
            EntitlementViewPagerAdapter entitlementViewPagerAdapter = this;
            if (entitlement.getType() == Entitlement.Type.TICKET || entitlement.getType() == Entitlement.Type.ANNUAL_PASS || entitlement.getType() == Entitlement.Type.THEATRE_TICKET || entitlement.getType() == Entitlement.Type.DATED_THEME_TICKET || entitlement.getType() == Entitlement.Type.TICKET_ORDER || entitlement.getType() == Entitlement.Type.WDW_ENTITLEMENT || entitlement.getType() == Entitlement.Type.MAIN_ENTRANCE_PASS) {
                if (entitlementViewPagerAdapter.firstTicketIndex == -1) {
                    entitlementViewPagerAdapter.updateFirstTicketIndex();
                }
                if ("BLOCKED".equals(entitlement.getStatus())) {
                    String blockedPassColor = entitlementViewPagerAdapter.couchbaseResourceManager.getBlockedPassColor();
                    String blockedPassTextColor = entitlementViewPagerAdapter.couchbaseResourceManager.getBlockedPassTextColor();
                    if (y.b(blockedPassColor)) {
                        entitlementViewPagerAdapter.setBrickColor(view, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_brick_color));
                    } else {
                        try {
                            entitlementViewPagerAdapter.setBrickColor(view, Color.parseColor(blockedPassColor));
                        } catch (Exception e) {
                            e.getMessage();
                            entitlementViewPagerAdapter.setBrickColor(view, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_brick_color));
                        }
                    }
                    if (y.b(blockedPassTextColor)) {
                        setTextColor(textView, textView2, textView3, textView4, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_text_color));
                        return;
                    }
                    try {
                        entitlementViewPagerAdapter.setTextColor(textView, textView2, textView3, textView4, Color.parseColor(blockedPassTextColor));
                        return;
                    } catch (Exception e2) {
                        e2.getMessage();
                        setTextColor(textView, textView2, textView3, textView4, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_text_color));
                        return;
                    }
                }
                if (TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, entitlementViewPagerAdapter.time) || entitlement.isGrayOutBarcode()) {
                    String expiredTicketColor = entitlementViewPagerAdapter.couchbaseResourceManager.getExpiredTicketColor();
                    String expiredTicketTextColor = entitlementViewPagerAdapter.couchbaseResourceManager.getExpiredTicketTextColor();
                    if (y.b(expiredTicketColor)) {
                        entitlementViewPagerAdapter.setBrickColor(view, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_brick_color));
                    } else {
                        try {
                            entitlementViewPagerAdapter.setBrickColor(view, Color.parseColor(expiredTicketColor));
                        } catch (Exception e3) {
                            e3.getMessage();
                            entitlementViewPagerAdapter.setBrickColor(view, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_brick_color));
                        }
                    }
                    if (y.b(expiredTicketTextColor)) {
                        setTextColor(textView, textView2, textView3, textView4, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_text_color));
                        return;
                    }
                    try {
                        entitlementViewPagerAdapter.setTextColor(textView, textView2, textView3, textView4, Color.parseColor(expiredTicketTextColor));
                        return;
                    } catch (Exception e4) {
                        e4.getMessage();
                        setTextColor(textView, textView2, textView3, textView4, androidx.core.content.a.getColor(view.getContext(), R.color.blocked_expired_text_color));
                        return;
                    }
                }
                String sku = entitlement.getSku();
                boolean zIsCertificate = entitlementViewPagerAdapter.isCertificate(entitlement);
                boolean z = y.b(entitlement.getEntitlementId()) || entitlement.getEntitlementId().trim().length() == 0;
                boolean z2 = entitlement instanceof MainEntrancePassEntitlement;
                String productInstanceId = entitlement.getProductInstanceId();
                String productTypeId = entitlement.getProductTypeId();
                String id = entitlement.getCategory() != null ? entitlement.getCategory().getId() : "";
                boolean z3 = entitlementViewPagerAdapter.disneyThemePark == DisneyThemePark.WDW && !zIsCertificate;
                boolean z4 = z3 && entitlementViewPagerAdapter.isPriorToValidStartDate(entitlement);
                String withinValidityWindowColor = (!z3 || z4) ? "" : entitlementViewPagerAdapter.couchbaseResourceManager.getWithinValidityWindowColor();
                String futureValidStartDateColor = z4 ? entitlementViewPagerAdapter.couchbaseResourceManager.getFutureValidStartDateColor() : "";
                String exchangeCertificateColor = (zIsCertificate || z) ? entitlementViewPagerAdapter.couchbaseResourceManager.getExchangeCertificateColor() : "";
                String mainEntrancePassColor = z2 != 0 ? entitlementViewPagerAdapter.couchbaseResourceManager.getMainEntrancePassColor() : "";
                String skuColor = entitlementViewPagerAdapter.couchbaseResourceManager.getSkuColor(sku);
                String productInstanceColor = entitlementViewPagerAdapter.couchbaseResourceManager.getProductInstanceColor(productInstanceId);
                String productTypeColor = entitlementViewPagerAdapter.couchbaseResourceManager.getProductTypeColor(productTypeId);
                String categoryColor = entitlementViewPagerAdapter.couchbaseResourceManager.getCategoryColor(id);
                String withinValidityWindowTextColor = (!z3 || z4) ? "" : entitlementViewPagerAdapter.couchbaseResourceManager.getWithinValidityWindowTextColor();
                String futureValidStartDateTextColor = z4 ? entitlementViewPagerAdapter.couchbaseResourceManager.getFutureValidStartDateTextColor() : "";
                String exchangeCertificateTextColor = (zIsCertificate || z) ? entitlementViewPagerAdapter.couchbaseResourceManager.getExchangeCertificateTextColor() : "";
                String mainEntrancePassTextColor = z2 != 0 ? entitlementViewPagerAdapter.couchbaseResourceManager.getMainEntrancePassTextColor() : "";
                String[] strArr = {futureValidStartDateColor, withinValidityWindowColor, exchangeCertificateColor, mainEntrancePassColor, skuColor, productInstanceColor, productTypeColor, categoryColor};
                String[] strArr2 = {futureValidStartDateTextColor, withinValidityWindowTextColor, exchangeCertificateTextColor, mainEntrancePassTextColor, entitlementViewPagerAdapter.couchbaseResourceManager.getSkuTextColor(sku), entitlementViewPagerAdapter.couchbaseResourceManager.getProductInstanceTextColor(productInstanceId), entitlementViewPagerAdapter.couchbaseResourceManager.getProductTypeTextColor(productTypeId), entitlementViewPagerAdapter.couchbaseResourceManager.getCategoryTextColor(id)};
                String[] strArr3 = {entitlementViewPagerAdapter.couchbaseResourceManager.getExchangeCertificateTopImage(), entitlementViewPagerAdapter.couchbaseResourceManager.getMainEntrancePassTopImage(), entitlementViewPagerAdapter.couchbaseResourceManager.getSkuTopImage(sku), entitlementViewPagerAdapter.couchbaseResourceManager.getProductInstanceTopImage(productInstanceId), entitlementViewPagerAdapter.couchbaseResourceManager.getProductTypeTopImage(productTypeId), entitlementViewPagerAdapter.couchbaseResourceManager.getCategoryTopImage(id)};
                String[] strArr4 = {entitlementViewPagerAdapter.couchbaseResourceManager.getExchangeCertificateBottomImage(), entitlementViewPagerAdapter.couchbaseResourceManager.getMainEntrancePassBottomImage(), entitlementViewPagerAdapter.couchbaseResourceManager.getSkuBottomImage(sku), entitlementViewPagerAdapter.couchbaseResourceManager.getProductInstanceBottomImage(productInstanceId), entitlementViewPagerAdapter.couchbaseResourceManager.getProductTypeBottomImage(productTypeId), entitlementViewPagerAdapter.couchbaseResourceManager.getCategoryBottomImage(id)};
                int i3 = 0;
                while (true) {
                    if (i3 >= 8) {
                        break;
                    }
                    String str = strArr[i3];
                    if (y.b(str)) {
                        entitlementViewPagerAdapter.setBrickColor(view, Color.parseColor(EntitlementViewPager.headerColorsArray[entitlementViewPagerAdapter.getColorIndex(i)]));
                        i3++;
                    } else {
                        try {
                            entitlementViewPagerAdapter.setBrickColor(view, Color.parseColor(str));
                            break;
                        } catch (Exception e5) {
                            e5.getMessage();
                            entitlementViewPagerAdapter.setBrickColor(view, Color.parseColor(EntitlementViewPager.headerColorsArray[entitlementViewPagerAdapter.getColorIndex(i)]));
                        }
                    }
                }
                int i4 = 0;
                for (i2 = 8; i4 < i2; i2 = i2) {
                    String str2 = strArr2[i4];
                    if (y.b(str2)) {
                        entitlementViewPagerAdapter = this;
                        entitlementViewPagerAdapter.setTextColor(textView, textView2, textView3, textView4, -1);
                        i4++;
                    } else {
                        try {
                            entitlementViewPagerAdapter.setTextColor(textView, textView2, textView3, textView4, Color.parseColor(str2));
                            entitlementViewPagerAdapter = this;
                            break;
                        } catch (Exception e6) {
                            e6.getMessage();
                            entitlementViewPagerAdapter = this;
                            entitlementViewPagerAdapter.setTextColor(textView, textView2, textView3, textView4, -1);
                        }
                    }
                }
                if ("BLOCKED".equals(entitlement.getStatus()) || TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, entitlementViewPagerAdapter.time) || entitlement.isGrayOutBarcode()) {
                    return;
                }
                String str3 = null;
                if (imageView != null) {
                    String str4 = null;
                    for (int i5 = 0; i5 < 6; i5++) {
                        str4 = strArr3[i5];
                        if ((i5 == 0 && (zIsCertificate || z)) || ((i5 == 1 && z2) || (i5 > 1 && !y.b(str4)))) {
                            break;
                        }
                    }
                    entitlementViewPagerAdapter.setBrickImage(imageView, str4);
                }
                if (imageView2 != null) {
                    for (int i6 = 0; i6 < 6; i6++) {
                        str3 = strArr4[i6];
                        if ((i6 == 0 && (zIsCertificate || z)) || ((i6 == 1 && z2 != 0) || (i6 > 1 && !y.b(str3)))) {
                            break;
                        }
                    }
                    entitlementViewPagerAdapter.setBrickImage(imageView2, str3);
                }
            }
        }

        public static /* synthetic */ boolean c(ParkAccessDetails parkAccessDetails) {
            return parkAccessDetails.getDaysAllowed() > 0 && parkAccessDetails.getDaysRemaining() >= EntitlementViewPager.NO_DAYS_REMAINING && parkAccessDetails.getDaysRemaining() <= EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
        }

        private int compareDate(String str, String str2) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy", this.time.r());
                return simpleDateFormat.parse(str).compareTo(simpleDateFormat.parse(str2));
            } catch (ParseException e) {
                e.printStackTrace();
                return 0;
            }
        }

        public static /* synthetic */ boolean e(Entitlement entitlement, Schedule schedule) {
            return (schedule.getType() == Schedule.ScheduleType.OPERATING && schedule.getFacilityId().split(";")[0].equals(((TicketEntitlement) entitlement).getParkId())) ? false : true;
        }

        public static /* synthetic */ boolean g(ParkAccessDetails parkAccessDetails) {
            return parkAccessDetails.getDaysAllowed() > 0 && parkAccessDetails.getDaysRemaining() >= EntitlementViewPager.NO_DAYS_REMAINING && parkAccessDetails.getDaysRemaining() <= EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
        }

        private int getColorIndex(int i) {
            int length = (i - this.firstTicketIndex) % EntitlementViewPager.headerColorsArray.length;
            if (length < 0) {
                return 0;
            }
            return length;
        }

        private String getCurrentDate() {
            return new SimpleDateFormat("MM/dd/yyyy", this.time.r()).format(this.time.i().getTime());
        }

        private String getDateWithFormat(SimpleDateFormat simpleDateFormat, String str) {
            return x.g(str, new SimpleDateFormat("MM/dd/yyyy", this.time.r()), simpleDateFormat);
        }

        private View getDatedTicketView(ViewGroup viewGroup, Entitlement entitlement, int i) {
            DatedTicketViewHolder datedTicketViewHolder;
            View recycledView = getRecycledView();
            Object tag = recycledView == null ? null : recycledView.getTag();
            if (tag instanceof DatedTicketViewHolder) {
                datedTicketViewHolder = (DatedTicketViewHolder) tag;
                datedTicketViewHolder.clean();
            } else {
                recycledView = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.single_item_card_box_adapter_dated_ticket_view, viewGroup, false);
                datedTicketViewHolder = new DatedTicketViewHolder();
                datedTicketViewHolder.layoutTicketHeader = (LinearLayout) recycledView.findViewById(R.id.layout_ticket_header);
                datedTicketViewHolder.ownerName = (TextView) recycledView.findViewById(R.id.owner_name);
                datedTicketViewHolder.cardName = (TextView) recycledView.findViewById(R.id.card_name);
                datedTicketViewHolder.ticketDate = (TextView) recycledView.findViewById(R.id.ticket_date);
                datedTicketViewHolder.barcodeImage = (ImageView) recycledView.findViewById(R.id.barcode_image);
                datedTicketViewHolder.barcodeNum = (TextView) recycledView.findViewById(R.id.barcode_number);
            }
            DatedTicketEntitlement datedTicketEntitlement = (DatedTicketEntitlement) entitlement;
            datedTicketViewHolder.ownerName.setText(datedTicketEntitlement.getGuestFullName());
            datedTicketViewHolder.cardName.setText(datedTicketEntitlement.getEntitlementName());
            datedTicketViewHolder.ticketDate.setText(datedTicketEntitlement.getFormattedDate());
            datedTicketViewHolder.barcodeNum.setText(datedTicketEntitlement.getEntitlementId());
            setBarcodeImage(datedTicketEntitlement.getEntitlementId(), datedTicketViewHolder.barcodeImage, null, "BLOCKED".equals(entitlement.getStatus()), isInHideBarcodeList(entitlement));
            assignHeaderColor(datedTicketViewHolder.layoutTicketHeader, datedTicketViewHolder.ownerName, datedTicketViewHolder.cardName, null, null, null, null, datedTicketEntitlement, i);
            recycledView.setTag(datedTicketViewHolder);
            return recycledView;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x041c  */
        /* JADX WARN: Code duplicated, block: B:103:0x0439  */
        /* JADX WARN: Code duplicated, block: B:104:0x043e  */
        /* JADX WARN: Code duplicated, block: B:106:0x0444  */
        /* JADX WARN: Code duplicated, block: B:109:0x044b  */
        /* JADX WARN: Code duplicated, block: B:111:0x045d  */
        /* JADX WARN: Code duplicated, block: B:113:0x0463  */
        /* JADX WARN: Code duplicated, block: B:114:0x0474  */
        /* JADX WARN: Code duplicated, block: B:117:0x049b  */
        /* JADX WARN: Code duplicated, block: B:118:0x049d  */
        /* JADX WARN: Code duplicated, block: B:120:0x04a3  */
        /* JADX WARN: Code duplicated, block: B:123:0x04aa  */
        /* JADX WARN: Code duplicated, block: B:125:0x04b9  */
        /* JADX WARN: Code duplicated, block: B:127:0x04bf  */
        /* JADX WARN: Code duplicated, block: B:128:0x04cd  */
        /* JADX WARN: Code duplicated, block: B:131:0x04f4  */
        /* JADX WARN: Code duplicated, block: B:132:0x04f6  */
        /* JADX WARN: Code duplicated, block: B:135:0x050c  */
        /* JADX WARN: Code duplicated, block: B:138:0x0523  */
        /* JADX WARN: Code duplicated, block: B:141:0x054c  */
        /* JADX WARN: Code duplicated, block: B:144:0x056d  */
        /* JADX WARN: Code duplicated, block: B:146:0x0573  */
        /* JADX WARN: Code duplicated, block: B:147:0x0575  */
        /* JADX WARN: Code duplicated, block: B:151:0x0593  */
        /* JADX WARN: Code duplicated, block: B:154:0x059f  */
        /* JADX WARN: Code duplicated, block: B:171:0x05fb  */
        /* JADX WARN: Code duplicated, block: B:177:0x060e  */
        /* JADX WARN: Code duplicated, block: B:181:0x0619  */
        /* JADX WARN: Code duplicated, block: B:182:0x061b  */
        /* JADX WARN: Code duplicated, block: B:185:0x0628  */
        /* JADX WARN: Code duplicated, block: B:186:0x062b  */
        /* JADX WARN: Code duplicated, block: B:257:0x07f8  */
        /* JADX WARN: Code duplicated, block: B:260:0x080e  */
        /* JADX WARN: Code duplicated, block: B:262:0x0822  */
        /* JADX WARN: Code duplicated, block: B:263:0x0828  */
        /* JADX WARN: Code duplicated, block: B:268:0x083c  */
        /* JADX WARN: Code duplicated, block: B:271:0x0843  */
        /* JADX WARN: Code duplicated, block: B:273:0x0849  */
        /* JADX WARN: Code duplicated, block: B:274:0x084b  */
        /* JADX WARN: Code duplicated, block: B:275:0x0859  */
        /* JADX WARN: Code duplicated, block: B:277:0x085f  */
        /* JADX WARN: Code duplicated, block: B:278:0x086d  */
        /* JADX WARN: Code duplicated, block: B:281:0x08c1  */
        /* JADX WARN: Code duplicated, block: B:283:0x08d1  */
        /* JADX WARN: Code duplicated, block: B:285:0x08d5  */
        /* JADX WARN: Code duplicated, block: B:287:0x08da  */
        /* JADX WARN: Code duplicated, block: B:291:0x08e5 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:293:0x08ea  */
        /* JADX WARN: Code duplicated, block: B:296:0x08f2 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:298:0x08f6  */
        /* JADX WARN: Code duplicated, block: B:301:0x08fd  */
        /* JADX WARN: Code duplicated, block: B:302:0x0928  */
        /* JADX WARN: Code duplicated, block: B:304:0x092f  */
        /* JADX WARN: Code duplicated, block: B:305:0x095a  */
        /* JADX WARN: Code duplicated, block: B:307:0x0960  */
        /* JADX WARN: Code duplicated, block: B:308:0x0989  */
        /* JADX WARN: Code duplicated, block: B:310:0x098d  */
        /* JADX WARN: Code duplicated, block: B:313:0x099e  */
        /* JADX WARN: Code duplicated, block: B:315:0x09a1  */
        /* JADX WARN: Code duplicated, block: B:317:0x09b2  */
        /* JADX WARN: Code duplicated, block: B:318:0x09b5  */
        /* JADX WARN: Code duplicated, block: B:321:0x09bb  */
        /* JADX WARN: Code duplicated, block: B:324:0x09cd  */
        /* JADX WARN: Code duplicated, block: B:327:0x09eb  */
        /* JADX WARN: Code duplicated, block: B:329:0x09ff A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:330:0x0a01  */
        /* JADX WARN: Code duplicated, block: B:333:0x0a0d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:338:0x0a22  */
        /* JADX WARN: Code duplicated, block: B:340:0x0a28  */
        /* JADX WARN: Code duplicated, block: B:341:0x0a36  */
        /* JADX WARN: Code duplicated, block: B:344:0x0a61  */
        /* JADX WARN: Code duplicated, block: B:347:0x0a6d  */
        /* JADX WARN: Code duplicated, block: B:350:0x0a8c  */
        /* JADX WARN: Code duplicated, block: B:352:0x0a90  */
        /* JADX WARN: Code duplicated, block: B:354:0x0aab A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:356:0x0aaf A[PHI: r2 r4 r11 r13 r14 r15 r43
  0x0aaf: PHI (r2v11 android.content.Context) = (r2v8 android.content.Context), (r2v8 android.content.Context), (r2v12 android.content.Context) binds: [B:360:0x0aca, B:365:0x0ad7, B:355:0x0aad] A[DONT_GENERATE, DONT_INLINE]
  0x0aaf: PHI (r4v53 int) = (r4v23 int), (r4v23 int), (r4v54 int) binds: [B:360:0x0aca, B:365:0x0ad7, B:355:0x0aad] A[DONT_GENERATE, DONT_INLINE]
  0x0aaf: PHI (r11v12 java.lang.CharSequence) = (r11v9 java.lang.CharSequence), (r11v9 java.lang.CharSequence), (r11v13 java.lang.CharSequence) binds: [B:360:0x0aca, B:365:0x0ad7, B:355:0x0aad] A[DONT_GENERATE, DONT_INLINE]
  0x0aaf: PHI (r13v7 java.lang.String) = (r13v4 java.lang.String), (r13v4 java.lang.String), (r13v8 java.lang.String) binds: [B:360:0x0aca, B:365:0x0ad7, B:355:0x0aad] A[DONT_GENERATE, DONT_INLINE]
  0x0aaf: PHI (r14v8 com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager$TicketsAndPassesEntitlementViewHolder) = 
  (r14v5 com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager$TicketsAndPassesEntitlementViewHolder)
  (r14v5 com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager$TicketsAndPassesEntitlementViewHolder)
  (r14v9 com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager$TicketsAndPassesEntitlementViewHolder)
 binds: [B:360:0x0aca, B:365:0x0ad7, B:355:0x0aad] A[DONT_GENERATE, DONT_INLINE]
  0x0aaf: PHI (r15v13 int) = (r15v2 int), (r15v2 int), (r15v14 int) binds: [B:360:0x0aca, B:365:0x0ad7, B:355:0x0aad] A[DONT_GENERATE, DONT_INLINE]
  0x0aaf: PHI (r43v8 boolean) = (r43v2 boolean), (r43v2 boolean), (r43v10 boolean) binds: [B:360:0x0aca, B:365:0x0ad7, B:355:0x0aad] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:359:0x0ab9  */
        /* JADX WARN: Code duplicated, block: B:362:0x0acd  */
        /* JADX WARN: Code duplicated, block: B:364:0x0ad3  */
        /* JADX WARN: Code duplicated, block: B:367:0x0ada  */
        /* JADX WARN: Code duplicated, block: B:368:0x0ae8  */
        /* JADX WARN: Code duplicated, block: B:370:0x0aee  */
        /* JADX WARN: Code duplicated, block: B:371:0x0afc  */
        /* JADX WARN: Code duplicated, block: B:373:0x0b15  */
        /* JADX WARN: Code duplicated, block: B:375:0x0b25 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:379:0x0b37  */
        /* JADX WARN: Code duplicated, block: B:382:0x0b45  */
        /* JADX WARN: Code duplicated, block: B:384:0x0b4b  */
        /* JADX WARN: Code duplicated, block: B:387:0x0b52  */
        /* JADX WARN: Code duplicated, block: B:389:0x0b69  */
        /* JADX WARN: Code duplicated, block: B:391:0x0b6f  */
        /* JADX WARN: Code duplicated, block: B:392:0x0b80  */
        /* JADX WARN: Code duplicated, block: B:394:0x0ba3  */
        /* JADX WARN: Code duplicated, block: B:396:0x0bb1 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:397:0x0bb3 A[PHI: r45
  0x0bb3: PHI (r45v6 boolean) = (r45v1 boolean), (r45v1 boolean), (r45v7 boolean) binds: [B:400:0x0bbb, B:405:0x0bc8, B:396:0x0bb1] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:399:0x0bb7  */
        /* JADX WARN: Code duplicated, block: B:402:0x0bbe  */
        /* JADX WARN: Code duplicated, block: B:404:0x0bc4  */
        /* JADX WARN: Code duplicated, block: B:407:0x0bcb  */
        /* JADX WARN: Code duplicated, block: B:409:0x0bda  */
        /* JADX WARN: Code duplicated, block: B:411:0x0be0  */
        /* JADX WARN: Code duplicated, block: B:412:0x0bee  */
        /* JADX WARN: Code duplicated, block: B:415:0x0c28  */
        /* JADX WARN: Code duplicated, block: B:416:0x0c2a A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:418:0x0c3f  */
        /* JADX WARN: Code duplicated, block: B:421:0x0c68  */
        /* JADX WARN: Code duplicated, block: B:424:0x0c89  */
        /* JADX WARN: Code duplicated, block: B:426:0x0c8f  */
        /* JADX WARN: Code duplicated, block: B:427:0x0c91  */
        /* JADX WARN: Code duplicated, block: B:430:0x0cb2  */
        /* JADX WARN: Code duplicated, block: B:433:0x0cc9  */
        /* JADX WARN: Code duplicated, block: B:441:0x0d17  */
        /* JADX WARN: Code duplicated, block: B:444:0x0d30  */
        /* JADX WARN: Code duplicated, block: B:447:0x0d3f  */
        /* JADX WARN: Code duplicated, block: B:448:0x0d4a  */
        /* JADX WARN: Code duplicated, block: B:457:0x0d68  */
        /* JADX WARN: Code duplicated, block: B:458:0x0d76  */
        /* JADX WARN: Code duplicated, block: B:462:0x0d89  */
        /* JADX WARN: Code duplicated, block: B:465:0x0d90  */
        /* JADX WARN: Code duplicated, block: B:466:0x0d9e  */
        /* JADX WARN: Code duplicated, block: B:471:0x0db3  */
        /* JADX WARN: Code duplicated, block: B:479:0x0dc6  */
        /* JADX WARN: Code duplicated, block: B:482:0x0dd3  */
        /* JADX WARN: Code duplicated, block: B:483:0x0dd6  */
        /* JADX WARN: Code duplicated, block: B:491:0x0df4  */
        /* JADX WARN: Code duplicated, block: B:518:0x0ef8  */
        /* JADX WARN: Code duplicated, block: B:519:0x0efa  */
        /* JADX WARN: Code duplicated, block: B:522:0x0f10  */
        /* JADX WARN: Code duplicated, block: B:524:0x0f18  */
        /* JADX WARN: Code duplicated, block: B:525:0x0f3f  */
        /* JADX WARN: Code duplicated, block: B:526:0x0f4a  */
        /* JADX WARN: Code duplicated, block: B:529:0x0f54  */
        /* JADX WARN: Code duplicated, block: B:531:0x0f5c  */
        /* JADX WARN: Code duplicated, block: B:532:0x0f83  */
        /* JADX WARN: Code duplicated, block: B:533:0x0f8e  */
        /* JADX WARN: Code duplicated, block: B:536:0x0f98  */
        /* JADX WARN: Code duplicated, block: B:538:0x0fa0  */
        /* JADX WARN: Code duplicated, block: B:539:0x0fc9  */
        /* JADX WARN: Code duplicated, block: B:540:0x0fd6  */
        /* JADX WARN: Code duplicated, block: B:544:0x0fed  */
        /* JADX WARN: Code duplicated, block: B:548:0x0ff8  */
        /* JADX WARN: Code duplicated, block: B:555:0x1008  */
        /* JADX WARN: Code duplicated, block: B:558:0x1012  */
        /* JADX WARN: Code duplicated, block: B:559:0x101f  */
        /* JADX WARN: Code duplicated, block: B:562:0x1029  */
        /* JADX WARN: Code duplicated, block: B:569:0x1079  */
        /* JADX WARN: Code duplicated, block: B:60:0x034b  */
        /* JADX WARN: Code duplicated, block: B:65:0x0357  */
        /* JADX WARN: Code duplicated, block: B:75:0x036f  */
        /* JADX WARN: Code duplicated, block: B:77:0x0381  */
        /* JADX WARN: Code duplicated, block: B:78:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:81:0x03b4  */
        /* JADX WARN: Code duplicated, block: B:89:0x03e6  */
        /* JADX WARN: Code duplicated, block: B:90:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:92:0x03f1  */
        /* JADX WARN: Code duplicated, block: B:95:0x03f8  */
        /* JADX WARN: Code duplicated, block: B:97:0x0408  */
        /* JADX WARN: Code duplicated, block: B:99:0x040e  */
        /* JADX WARN: Instruction removed from duplicated block: B:524:0x0f18, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:531:0x0f5c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:538:0x0fa0, please report this as an issue */
        private View getGenericTicketsAndPassesView(ViewGroup viewGroup, Entitlement entitlement, int i, int i2, boolean z) {
            TicketsAndPassesEntitlementViewHolder ticketsAndPassesEntitlementViewHolder;
            String str;
            String str2;
            TicketsAndPassesEntitlementViewHolder ticketsAndPassesEntitlementViewHolder2;
            Context context;
            String entitlementId;
            String str3;
            String str4;
            String str5;
            CharSequence charSequence;
            boolean z2;
            int daysRemaining;
            int waterParkDaysRemaining;
            int ogaDaysRemaining;
            boolean zIsMainEntrancePass;
            int i3;
            boolean z3;
            boolean z4;
            boolean z5;
            List parkAccessInformation;
            List list;
            List<ParkAccessDetails> list2;
            List<ParkAccessDetails> list3;
            List<ParkAccessDetails> list4;
            boolean z6;
            boolean z7;
            boolean zAddIndividualGateUsage;
            boolean zAddIndividualGateUsage2;
            String entitlementCarouselString;
            String string;
            CharSequence charSequence2;
            String str6;
            String str7;
            boolean z8;
            String str8;
            boolean z9;
            String entitlementCarouselString2;
            int i4;
            int i5;
            String str9;
            String str10;
            boolean z10;
            String entitlementCarouselString3;
            String str11;
            String config;
            String entitlementCarouselString4;
            int i6;
            int i7;
            CharSequence charSequence3;
            boolean z11;
            String strReplace;
            String strReplace2;
            String str12;
            String str13;
            String ogaUsageSkuLabel;
            String ogaUsageProductInstanceLabel;
            String ogaUsageOgaLabel;
            CharSequence charSequence4;
            boolean zAddIndividualGateUsage3;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            String string2;
            String entitlementCarouselString5;
            Context context2;
            String entitlementCarouselString6;
            Entitlement entitlement2;
            String str14;
            String string3;
            String string4;
            String string5;
            boolean z12;
            String string6;
            TicketsAndPassesEntitlementViewHolder ticketsAndPassesEntitlementViewHolder3;
            int i13;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            String str15;
            boolean z17;
            int i14;
            int i15;
            int i16;
            int i17;
            String formattedDate;
            String config2;
            CharSequence charSequence5;
            String strReplace3;
            String strReplace4;
            int i18;
            String ogaUsageSkuLabel2;
            String ogaUsageProductInstanceLabel2;
            String ogaUsageOgaLabel2;
            String entitlementName;
            String str16;
            CouchbaseResourceManager couchbaseResourceManager;
            String str17;
            View recycledView = getRecycledView();
            Object tag = recycledView == null ? null : recycledView.getTag();
            Context context3 = viewGroup.getContext();
            int useCount = entitlement.getUseCount();
            String entitlementCarouselString7 = this.couchbaseResourceManager.getEntitlementCarouselString("exchCertDaysRemainingLabel");
            String entitlementCarouselString8 = this.couchbaseResourceManager.getEntitlementCarouselString("exchCertTextColor");
            String entitlementCarouselString9 = this.couchbaseResourceManager.getEntitlementCarouselString("seeImportantDetailsLabel");
            if (tag instanceof TicketsAndPassesEntitlementViewHolder) {
                ticketsAndPassesEntitlementViewHolder = (TicketsAndPassesEntitlementViewHolder) tag;
                ticketsAndPassesEntitlementViewHolder.clean();
            } else {
                recycledView = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
                ticketsAndPassesEntitlementViewHolder = new TicketsAndPassesEntitlementViewHolder();
                ticketsAndPassesEntitlementViewHolder.layoutPassHeader = recycledView.findViewById(R.id.layout_pass_header);
                ticketsAndPassesEntitlementViewHolder.layoutValidDaysRemaining = (LinearLayout) recycledView.findViewById(R.id.valid_days_remaining_layout_group);
                ticketsAndPassesEntitlementViewHolder.layoutWpsOgaValidVisitsRemaining = (LinearLayout) recycledView.findViewById(R.id.wps_oga_valid_visits_remaining_layout_group);
                ticketsAndPassesEntitlementViewHolder.layoutOgaValidVisitsRemaining = (LinearLayout) recycledView.findViewById(R.id.oga_valid_visits_remaining_layout_group);
                ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining = (LinearLayout) recycledView.findViewById(R.id.individual_gates_theme_park_valid_days_remaining_layout_group);
                ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesWaterParkValidDaysRemaining = (LinearLayout) recycledView.findViewById(R.id.individual_gates_water_park_valid_days_remaining_layout_group);
                ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesOgaValidDaysRemaining = (LinearLayout) recycledView.findViewById(R.id.individual_gates_oga_valid_days_remaining_layout_group);
                ticketsAndPassesEntitlementViewHolder.layoutValidTicketDates = (LinearLayout) recycledView.findViewById(R.id.valid_dates_layout_group);
                ticketsAndPassesEntitlementViewHolder.layoutBarcodeImage = (LinearLayout) recycledView.findViewById(R.id.barcode_image_layout_group);
                ticketsAndPassesEntitlementViewHolder.frameLayoutBarcodeImage = (FrameLayout) recycledView.findViewById(R.id.barcode_image_framelayout);
                ticketsAndPassesEntitlementViewHolder.cardName = (TextView) recycledView.findViewById(R.id.card_name);
                ticketsAndPassesEntitlementViewHolder.addOnsName = (TextView) recycledView.findViewById(R.id.add_ons_name);
                ticketsAndPassesEntitlementViewHolder.ageGroup = (TextView) recycledView.findViewById(R.id.age_group);
                ticketsAndPassesEntitlementViewHolder.ownerName = (TextView) recycledView.findViewById(R.id.owner_name);
                ticketsAndPassesEntitlementViewHolder.themeParksLabel = (TextView) recycledView.findViewById(R.id.theme_parks_label);
                ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining = (TextView) recycledView.findViewById(R.id.theme_parks_days_remaining);
                ticketsAndPassesEntitlementViewHolder.wpsOgaLabel = (TextView) recycledView.findViewById(R.id.wps_oga_label);
                ticketsAndPassesEntitlementViewHolder.wpsOgaVisitsRemaining = (TextView) recycledView.findViewById(R.id.wps_oga_visits_remaining);
                ticketsAndPassesEntitlementViewHolder.ogaLabel = (TextView) recycledView.findViewById(R.id.oga_label);
                ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining = (TextView) recycledView.findViewById(R.id.oga_visits_remaining);
                ticketsAndPassesEntitlementViewHolder.barcodeValidityText = (TextView) recycledView.findViewById(R.id.validity_label);
                ticketsAndPassesEntitlementViewHolder.barcodeValidDate = (TextView) recycledView.findViewById(R.id.valid_dates);
                ticketsAndPassesEntitlementViewHolder.barcodeImage = (ImageView) recycledView.findViewById(R.id.barcode_image);
                ticketsAndPassesEntitlementViewHolder.barcodeNum = (TextView) recycledView.findViewById(R.id.barcode_number);
                ticketsAndPassesEntitlementViewHolder.resortPackageText = (TextView) recycledView.findViewById(R.id.resort_package_tv);
                ticketsAndPassesEntitlementViewHolder.entitlementBrick = recycledView.findViewById(R.id.entitlement_brick);
                TextView textView = (TextView) recycledView.findViewById(R.id.see_important_details);
                ticketsAndPassesEntitlementViewHolder.seeImportantDetails = textView;
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$getGenericTicketsAndPassesView$0(view);
                    }
                });
                ticketsAndPassesEntitlementViewHolder.topBrickImage = (ImageView) recycledView.findViewById(R.id.img_top_brick);
                ticketsAndPassesEntitlementViewHolder.bottomBrickImage = (ImageView) recycledView.findViewById(R.id.img_bottom_brick);
                ticketsAndPassesEntitlementViewHolder.layoutParkHours = (LinearLayout) recycledView.findViewById(R.id.park_hours_layout_group);
                ticketsAndPassesEntitlementViewHolder.parkHoursLabel = (TextView) recycledView.findViewById(R.id.park_hours_label);
                ticketsAndPassesEntitlementViewHolder.parkHoursValue = (TextView) recycledView.findViewById(R.id.park_hours);
            }
            View view = recycledView;
            if (entitlement instanceof GuestName) {
                String guestFullName = ((GuestName) entitlement).getGuestFullName();
                if (z && this.disneyThemePark == DisneyThemePark.DLR && !y.b(entitlement.getEntitlementId()) && ChangeTicketDelegate.THEME_PARK_ENTITLEMENT_TYPE.equals(entitlement.getCategory().getId())) {
                    String strSubstring = entitlement.getEntitlementId().substring(entitlement.getEntitlementId().length() - 4);
                    guestFullName = y.b(guestFullName) ? String.format(context3.getString(R.string.tickets_and_passes_confirmation_id_ending_format), strSubstring) : String.format(context3.getString(R.string.tickets_and_passes_confirmation_nick_name_format), guestFullName, strSubstring);
                }
                ticketsAndPassesEntitlementViewHolder.ownerName.setText(guestFullName);
            }
            if (entitlement instanceof AgeGroup) {
                String ageGroup = ((AgeGroup) entitlement).getAgeGroup();
                if (CollectionUtils.isEmpty(entitlement.getEntitlementAddOns())) {
                    entitlementName = entitlement.getEntitlementName() + TicketsAndPassesStringUtils.VALID_NEW_LINE + ageGroup;
                    ticketsAndPassesEntitlementViewHolder.addOnsName.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.ageGroup.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.cardName.setMinLines(3);
                    str16 = "";
                } else {
                    entitlementName = entitlement.getEntitlementName();
                    ticketsAndPassesEntitlementViewHolder.cardName.setMinLines(1);
                    ticketsAndPassesEntitlementViewHolder.cardName.setMaxLines(3);
                    ticketsAndPassesEntitlementViewHolder.cardName.setEllipsize(TextUtils.TruncateAt.END);
                    androidx.core.widget.i.f(ticketsAndPassesEntitlementViewHolder.cardName, 0);
                    ticketsAndPassesEntitlementViewHolder.ageGroup.setVisibility(0);
                    ticketsAndPassesEntitlementViewHolder.ageGroup.setText(ageGroup);
                    if (entitlement.getEntitlementAddOns().size() > 1) {
                        couchbaseResourceManager = this.couchbaseResourceManager;
                        str17 = "prefixAddOnMultiLabel";
                    } else {
                        couchbaseResourceManager = this.couchbaseResourceManager;
                        str17 = "prefixAddOnLabel";
                    }
                    str16 = couchbaseResourceManager.getEntitlementCarouselString(str17) + String.join(TicketsAndPassesAccessibilityUtil.LABEL_SEPARATOR, entitlement.getEntitlementAddOns());
                    ticketsAndPassesEntitlementViewHolder.addOnsName.setVisibility(0);
                    ticketsAndPassesEntitlementViewHolder.addOnsName.setText(str16);
                }
                ticketsAndPassesEntitlementViewHolder.cardName.setText(entitlementName);
                str = ageGroup;
                str2 = str16;
            } else {
                str = "";
                str2 = str;
            }
            if (entitlement instanceof AnnualPassEntitlement) {
                AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) entitlement;
                boolean zB = y.b(annualPassEntitlement.getFormattedDate());
                int remainingUse = (annualPassEntitlement.getDaysRemaining() == EntitlementViewPager.INVALID_DAYS_REMAINING && this.disneyThemePark == DisneyThemePark.DLR) ? annualPassEntitlement.getRemainingUse() : annualPassEntitlement.getDaysRemaining();
                int waterParkDaysRemaining2 = annualPassEntitlement.getWaterParkDaysRemaining();
                int ogaDaysRemaining2 = annualPassEntitlement.getOgaDaysRemaining();
                String entitlementCarouselString10 = this.couchbaseResourceManager.getEntitlementCarouselString("expiresDateLabel");
                String entitlementCarouselString11 = this.couchbaseResourceManager.getEntitlementCarouselString("activateByLabel");
                if (remainingUse >= EntitlementViewPager.NO_DAYS_REMAINING) {
                    i13 = EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                    z13 = remainingUse <= EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                    if (waterParkDaysRemaining2 >= EntitlementViewPager.NO_DAYS_REMAINING || waterParkDaysRemaining2 > i13) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (ogaDaysRemaining2 >= EntitlementViewPager.NO_DAYS_REMAINING || ogaDaysRemaining2 > i13) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (entitlement.getUseCount() == 0 && !annualPassEntitlement.isWDWAPRenewal() && !y.b(entitlementCarouselString11)) {
                        entitlementCarouselString10 = entitlementCarouselString11;
                    }
                    if (zB) {
                        z16 = z15;
                        str15 = "";
                        z17 = z14;
                    } else {
                        formattedDate = annualPassEntitlement.getFormattedDate();
                        if (TicketsAndPassesDateUtils.isFutureDate(annualPassEntitlement.getFormattedStartDate(), this.time)) {
                            entitlementCarouselString10 = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                            str15 = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), annualPassEntitlement.getFormattedStartDate(), annualPassEntitlement.getFormattedDate());
                        } else {
                            str15 = formattedDate;
                        }
                        config2 = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                        if (!y.b(config2)) {
                            config2 = TicketsAndPassesDateUtils.getFormattedDate(this.time, config2);
                        }
                        if (!y.b(config2) && TicketsAndPassesDateUtils.getDate(this.time, annualPassEntitlement.getFormattedDate()).after(TicketsAndPassesDateUtils.getDate(this.time, config2))) {
                            entitlementCarouselString10 = this.couchbaseResourceManager.getEntitlementCarouselString("temporaryExpiresDateLabel");
                            str15 = "";
                        }
                        if (remainingUse != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                            if (remainingUse == EntitlementViewPager.NO_DAYS_REMAINING) {
                                if (useCount == EntitlementViewPager.NO_USAGE) {
                                    charSequence5 = "[numDays]";
                                    z13 = false;
                                } else {
                                    ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                }
                            } else if (remainingUse == EntitlementViewPager.SINGLE_DAY) {
                                ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                            } else {
                                charSequence5 = "[numDays]";
                                ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence5, String.valueOf(remainingUse)));
                            }
                            charSequence5 = "[numDays]";
                        } else {
                            charSequence5 = "[numDays]";
                            z13 = false;
                        }
                        if (waterParkDaysRemaining2 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                            if (waterParkDaysRemaining2 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                if (useCount == EntitlementViewPager.NO_USAGE) {
                                    strReplace3 = "";
                                    strReplace4 = strReplace3;
                                    z17 = false;
                                } else {
                                    strReplace3 = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                    strReplace4 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                }
                            } else if (waterParkDaysRemaining2 == EntitlementViewPager.SINGLE_DAY) {
                                strReplace3 = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                strReplace4 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                            } else {
                                strReplace3 = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence5, String.valueOf(waterParkDaysRemaining2));
                                strReplace4 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence5, String.valueOf(waterParkDaysRemaining2));
                            }
                            z17 = true;
                        } else {
                            strReplace3 = "";
                            strReplace4 = strReplace3;
                            z17 = false;
                        }
                        if (ogaDaysRemaining2 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                            if (ogaDaysRemaining2 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                if (useCount == EntitlementViewPager.NO_USAGE) {
                                    z16 = false;
                                } else {
                                    ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                }
                            } else if (ogaDaysRemaining2 == EntitlementViewPager.SINGLE_DAY) {
                                ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                            } else {
                                ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence5, String.valueOf(ogaDaysRemaining2)));
                            }
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                        TextView textView2 = ticketsAndPassesEntitlementViewHolder.themeParksLabel;
                        if (z13) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        textView2.setVisibility(i18);
                        TextView textView3 = ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining;
                        textView3.setTextColor(textView3.getContext().getColor(R.color.text_dark_blue));
                        if (z17) {
                            if (z13 || !z16) {
                                ticketsAndPassesEntitlementViewHolder.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                ticketsAndPassesEntitlementViewHolder.wpsOgaVisitsRemaining.setText(strReplace3);
                            } else {
                                ticketsAndPassesEntitlementViewHolder.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaLabel"));
                                ticketsAndPassesEntitlementViewHolder.wpsOgaVisitsRemaining.setText(strReplace4);
                            }
                        }
                        ticketsAndPassesEntitlementViewHolder.wpsOgaLabel.setVisibility(0);
                        TextView textView4 = ticketsAndPassesEntitlementViewHolder.wpsOgaVisitsRemaining;
                        textView4.setTextColor(textView4.getContext().getColor(R.color.text_dark_blue));
                        if (z16) {
                            ogaUsageSkuLabel2 = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                            ogaUsageProductInstanceLabel2 = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                            ogaUsageOgaLabel2 = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                            if (ogaUsageSkuLabel2.isEmpty()) {
                                if (ogaUsageProductInstanceLabel2.isEmpty()) {
                                    ogaUsageSkuLabel2 = ogaUsageOgaLabel2;
                                } else {
                                    ogaUsageSkuLabel2 = ogaUsageProductInstanceLabel2;
                                }
                            }
                            ticketsAndPassesEntitlementViewHolder.ogaLabel.setText(ogaUsageSkuLabel2);
                        }
                        ticketsAndPassesEntitlementViewHolder.ogaLabel.setVisibility(0);
                        TextView textView5 = ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining;
                        textView5.setTextColor(textView5.getContext().getColor(R.color.text_dark_blue));
                    }
                    if (isCertificate(entitlement)) {
                        ticketsAndPassesEntitlementViewHolder.themeParksLabel.setVisibility(8);
                        ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(f0.n(entitlementCarouselString7.replace(TicketsAndPassesStringUtils.VALID_NEW_LINE, "<br>")));
                        try {
                            ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                        } catch (Exception e) {
                            e.printStackTrace();
                            TextView textView6 = ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining;
                            textView6.setTextColor(textView6.getContext().getColor(R.color.text_dark_blue));
                        }
                        z16 = false;
                        z17 = false;
                    }
                    ticketsAndPassesEntitlementViewHolder.layoutValidDaysRemaining.setVisibility(((isInHideTicketUsage(entitlement) && z13) || isCertificate(entitlement)) ? 0 : 8);
                    LinearLayout linearLayout = ticketsAndPassesEntitlementViewHolder.layoutWpsOgaValidVisitsRemaining;
                    if (isInHideTicketUsage(entitlement) && z17) {
                        i14 = 0;
                    } else {
                        i14 = 8;
                    }
                    linearLayout.setVisibility(i14);
                    LinearLayout linearLayout2 = ticketsAndPassesEntitlementViewHolder.layoutOgaValidVisitsRemaining;
                    if (isInHideTicketUsage(entitlement) && z16 && (!z13 || !z17)) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                    linearLayout2.setVisibility(i15);
                    LinearLayout linearLayout3 = ticketsAndPassesEntitlementViewHolder.layoutValidTicketDates;
                    if (zB) {
                        i16 = 8;
                    } else {
                        i16 = 0;
                    }
                    linearLayout3.setVisibility(i16);
                    TextView textView7 = ticketsAndPassesEntitlementViewHolder.barcodeValidDate;
                    if (y.b(str15)) {
                        i17 = 8;
                    } else {
                        i17 = 0;
                    }
                    textView7.setVisibility(i17);
                    ticketsAndPassesEntitlementViewHolder.seeImportantDetails.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.layoutParkHours.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesWaterParkValidDaysRemaining.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesOgaValidDaysRemaining.setVisibility(8);
                    entitlementId = annualPassEntitlement.getEntitlementId();
                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                    entitlement = entitlement;
                    context = context3;
                    str4 = entitlementCarouselString10;
                    str3 = str15;
                } else {
                    i13 = EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                }
                if (waterParkDaysRemaining2 >= EntitlementViewPager.NO_DAYS_REMAINING) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (ogaDaysRemaining2 >= EntitlementViewPager.NO_DAYS_REMAINING) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (entitlement.getUseCount() == 0) {
                    entitlementCarouselString10 = entitlementCarouselString11;
                }
                if (zB) {
                    formattedDate = annualPassEntitlement.getFormattedDate();
                    if (TicketsAndPassesDateUtils.isFutureDate(annualPassEntitlement.getFormattedStartDate(), this.time)) {
                        entitlementCarouselString10 = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                        str15 = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), annualPassEntitlement.getFormattedStartDate(), annualPassEntitlement.getFormattedDate());
                    } else {
                        str15 = formattedDate;
                    }
                    config2 = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                    if (!y.b(config2)) {
                        config2 = TicketsAndPassesDateUtils.getFormattedDate(this.time, config2);
                    }
                    if (!y.b(config2)) {
                        entitlementCarouselString10 = this.couchbaseResourceManager.getEntitlementCarouselString("temporaryExpiresDateLabel");
                        str15 = "";
                    }
                    if (remainingUse != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                        if (remainingUse == EntitlementViewPager.NO_DAYS_REMAINING) {
                            if (useCount == EntitlementViewPager.NO_USAGE) {
                                charSequence5 = "[numDays]";
                                z13 = false;
                            } else {
                                ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                            }
                        } else if (remainingUse == EntitlementViewPager.SINGLE_DAY) {
                            ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                        } else {
                            charSequence5 = "[numDays]";
                            ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence5, String.valueOf(remainingUse)));
                        }
                        charSequence5 = "[numDays]";
                    } else {
                        charSequence5 = "[numDays]";
                        z13 = false;
                    }
                    if (waterParkDaysRemaining2 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                        if (waterParkDaysRemaining2 == EntitlementViewPager.NO_DAYS_REMAINING) {
                            if (useCount == EntitlementViewPager.NO_USAGE) {
                                strReplace3 = "";
                                strReplace4 = strReplace3;
                                z17 = false;
                            } else {
                                strReplace3 = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                strReplace4 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                            }
                        } else if (waterParkDaysRemaining2 == EntitlementViewPager.SINGLE_DAY) {
                            strReplace3 = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                            strReplace4 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                        } else {
                            strReplace3 = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence5, String.valueOf(waterParkDaysRemaining2));
                            strReplace4 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence5, String.valueOf(waterParkDaysRemaining2));
                        }
                        z17 = true;
                    } else {
                        strReplace3 = "";
                        strReplace4 = strReplace3;
                        z17 = false;
                    }
                    if (ogaDaysRemaining2 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                        if (ogaDaysRemaining2 == EntitlementViewPager.NO_DAYS_REMAINING) {
                            if (useCount == EntitlementViewPager.NO_USAGE) {
                                z16 = false;
                            } else {
                                ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                            }
                        } else if (ogaDaysRemaining2 == EntitlementViewPager.SINGLE_DAY) {
                            ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                        } else {
                            ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence5, String.valueOf(ogaDaysRemaining2)));
                        }
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                    TextView textView8 = ticketsAndPassesEntitlementViewHolder.themeParksLabel;
                    if (z13) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    textView8.setVisibility(i18);
                    TextView textView9 = ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining;
                    textView9.setTextColor(textView9.getContext().getColor(R.color.text_dark_blue));
                    if (z17) {
                        if (z13) {
                            ticketsAndPassesEntitlementViewHolder.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                            ticketsAndPassesEntitlementViewHolder.wpsOgaVisitsRemaining.setText(strReplace3);
                        } else {
                            ticketsAndPassesEntitlementViewHolder.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                            ticketsAndPassesEntitlementViewHolder.wpsOgaVisitsRemaining.setText(strReplace3);
                        }
                    }
                    ticketsAndPassesEntitlementViewHolder.wpsOgaLabel.setVisibility(0);
                    TextView textView10 = ticketsAndPassesEntitlementViewHolder.wpsOgaVisitsRemaining;
                    textView10.setTextColor(textView10.getContext().getColor(R.color.text_dark_blue));
                    if (z16) {
                        ogaUsageSkuLabel2 = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                        ogaUsageProductInstanceLabel2 = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                        ogaUsageOgaLabel2 = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                        if (ogaUsageSkuLabel2.isEmpty()) {
                            if (ogaUsageProductInstanceLabel2.isEmpty()) {
                                ogaUsageSkuLabel2 = ogaUsageProductInstanceLabel2;
                            } else {
                                ogaUsageSkuLabel2 = ogaUsageOgaLabel2;
                            }
                        }
                        ticketsAndPassesEntitlementViewHolder.ogaLabel.setText(ogaUsageSkuLabel2);
                    }
                    ticketsAndPassesEntitlementViewHolder.ogaLabel.setVisibility(0);
                    TextView textView11 = ticketsAndPassesEntitlementViewHolder.ogaVisitsRemaining;
                    textView11.setTextColor(textView11.getContext().getColor(R.color.text_dark_blue));
                } else {
                    z16 = z15;
                    str15 = "";
                    z17 = z14;
                }
                if (isCertificate(entitlement)) {
                    ticketsAndPassesEntitlementViewHolder.themeParksLabel.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(f0.n(entitlementCarouselString7.replace(TicketsAndPassesStringUtils.VALID_NEW_LINE, "<br>")));
                    ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                    z16 = false;
                    z17 = false;
                }
                ticketsAndPassesEntitlementViewHolder.layoutValidDaysRemaining.setVisibility(((isInHideTicketUsage(entitlement) && z13) || isCertificate(entitlement)) ? 0 : 8);
                LinearLayout linearLayout4 = ticketsAndPassesEntitlementViewHolder.layoutWpsOgaValidVisitsRemaining;
                if (isInHideTicketUsage(entitlement)) {
                    i14 = 8;
                } else {
                    i14 = 8;
                }
                linearLayout4.setVisibility(i14);
                LinearLayout linearLayout5 = ticketsAndPassesEntitlementViewHolder.layoutOgaValidVisitsRemaining;
                if (isInHideTicketUsage(entitlement)) {
                    i15 = 8;
                } else {
                    i15 = 8;
                }
                linearLayout5.setVisibility(i15);
                LinearLayout linearLayout6 = ticketsAndPassesEntitlementViewHolder.layoutValidTicketDates;
                if (zB) {
                    i16 = 0;
                } else {
                    i16 = 8;
                }
                linearLayout6.setVisibility(i16);
                TextView textView12 = ticketsAndPassesEntitlementViewHolder.barcodeValidDate;
                if (y.b(str15)) {
                    i17 = 8;
                } else {
                    i17 = 0;
                }
                textView12.setVisibility(i17);
                ticketsAndPassesEntitlementViewHolder.seeImportantDetails.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.layoutParkHours.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesWaterParkValidDaysRemaining.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesOgaValidDaysRemaining.setVisibility(8);
                entitlementId = annualPassEntitlement.getEntitlementId();
                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                entitlement = entitlement;
                context = context3;
                str4 = entitlementCarouselString10;
                str3 = str15;
            } else if (entitlement instanceof MainEntrancePassEntitlement) {
                MainEntrancePassEntitlement mainEntrancePassEntitlement = (MainEntrancePassEntitlement) entitlement;
                int remainingUse2 = (mainEntrancePassEntitlement.getDaysRemaining() == EntitlementViewPager.INVALID_DAYS_REMAINING && this.disneyThemePark == DisneyThemePark.DLR) ? mainEntrancePassEntitlement.getRemainingUse() : mainEntrancePassEntitlement.getDaysRemaining();
                boolean z18 = remainingUse2 >= EntitlementViewPager.NO_DAYS_REMAINING && remainingUse2 <= EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                if (remainingUse2 == EntitlementViewPager.NO_DAYS_REMAINING) {
                    if (useCount == EntitlementViewPager.NO_USAGE) {
                        z18 = false;
                    } else {
                        ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("noDays"));
                    }
                } else if (remainingUse2 == EntitlementViewPager.SINGLE_DAY) {
                    ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("oneDay"));
                } else {
                    ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(String.format(this.couchbaseResourceManager.getEntitlementCarouselString("daysFormatter").replace("{{numDays}}", "%s"), Integer.valueOf(remainingUse2)));
                }
                ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("daysRemainingLabel"));
                if (isCertificate(entitlement)) {
                    ticketsAndPassesEntitlementViewHolder.themeParksLabel.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(f0.n(entitlementCarouselString7.replace(TicketsAndPassesStringUtils.VALID_NEW_LINE, "<br>")));
                    try {
                        ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        TextView textView13 = ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining;
                        textView13.setTextColor(textView13.getContext().getColor(R.color.text_dark_blue));
                    }
                } else {
                    ticketsAndPassesEntitlementViewHolder.themeParksLabel.setVisibility(0);
                    TextView textView14 = ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining;
                    textView14.setTextColor(textView14.getContext().getColor(R.color.text_dark_blue));
                }
                ticketsAndPassesEntitlementViewHolder.layoutValidDaysRemaining.setVisibility(((isInHideTicketUsage(entitlement) || !z18) && !isCertificate(entitlement)) ? 8 : 0);
                ticketsAndPassesEntitlementViewHolder.layoutWpsOgaValidVisitsRemaining.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.layoutOgaValidVisitsRemaining.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.layoutValidTicketDates.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.barcodeValidDate.setVisibility(8);
                ticketsAndPassesEntitlementViewHolder.seeImportantDetails.setVisibility((CollectionUtils.isEmpty(mainEntrancePassEntitlement.getTicketPolicyItems()) || !mainEntrancePassEntitlement.isValidDatesHidden() || y.b(entitlementCarouselString9)) ? 8 : 0);
                ticketsAndPassesEntitlementViewHolder.layoutParkHours.setVisibility(8);
                entitlementId = mainEntrancePassEntitlement.getEntitlementId();
                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                entitlement = entitlement;
                str3 = "";
                str4 = str3;
                context = context3;
            } else if (entitlement instanceof TicketEntitlement) {
                TicketEntitlement ticketEntitlement = (TicketEntitlement) entitlement;
                boolean z19 = (y.b(ticketEntitlement.getFormattedDate()) && y.b(ticketEntitlement.getValidEndDate())) ? false : true;
                if (ticketEntitlement.getCategory() != null) {
                    str5 = entitlementCarouselString7;
                    String id = ticketEntitlement.getCategory().getId();
                    charSequence = TicketsAndPassesStringUtils.VALID_NEW_LINE;
                    boolean z20 = id.equals("SpecialEvent");
                    z2 = z20;
                    if (ticketEntitlement.getDaysRemaining() == EntitlementViewPager.INVALID_DAYS_REMAINING || this.disneyThemePark != DisneyThemePark.DLR) {
                        daysRemaining = ticketEntitlement.getDaysRemaining();
                    } else {
                        daysRemaining = ticketEntitlement.getRemainingUse();
                    }
                    waterParkDaysRemaining = ticketEntitlement.getWaterParkDaysRemaining();
                    ogaDaysRemaining = ticketEntitlement.getOgaDaysRemaining();
                    if (this.disneyThemePark == DisneyThemePark.DLR) {
                        string2 = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                        if (z2) {
                            string2 = "";
                            entitlementCarouselString5 = string2;
                            z9 = false;
                        } else {
                            entitlementCarouselString5 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                            if (daysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING || daysRemaining > EntitlementViewPager.MAXIMUM_DAYS_REMAINING) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                if (useCount == EntitlementViewPager.NO_USAGE) {
                                    z9 = false;
                                } else {
                                    ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("noDays"));
                                }
                            } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("oneDay"));
                            } else {
                                ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(String.format(this.couchbaseResourceManager.getEntitlementCarouselString("daysFormatter").replace("{{numDays}}", "%s"), Integer.valueOf(daysRemaining)));
                            }
                            ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("daysRemainingLabel"));
                        }
                        ticketsAndPassesEntitlementViewHolder.layoutWpsOgaValidVisitsRemaining.setVisibility(8);
                        ticketsAndPassesEntitlementViewHolder.layoutOgaValidVisitsRemaining.setVisibility(8);
                        ticketsAndPassesEntitlementViewHolder.layoutParkHours.setVisibility(8);
                        str10 = string2;
                        ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                        str9 = entitlementCarouselString5;
                        i5 = 8;
                        context = context3;
                        i4 = 0;
                        z8 = false;
                        z10 = false;
                        z4 = false;
                        zAddIndividualGateUsage = false;
                        zAddIndividualGateUsage2 = false;
                        entitlement = entitlement;
                    } else {
                        boolean zIsParkHopperPlus = ticketEntitlement.isParkHopperPlus();
                        zIsMainEntrancePass = ticketEntitlement.isMainEntrancePass();
                        if (daysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                            i3 = EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                            z3 = daysRemaining <= EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                            if (waterParkDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING || waterParkDaysRemaining > i3) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (ogaDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING || ogaDaysRemaining > i3) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            parkAccessInformation = ticketEntitlement.getParkAccessInformation();
                            if (parkAccessInformation != null) {
                                list = parkAccessInformation;
                                list2 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.c
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        return "THEME PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                                    }
                                }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                            } else {
                                list = parkAccessInformation;
                                list2 = null;
                            }
                            if (list != null) {
                                list3 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.d
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        return "WATER PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                                    }
                                }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                            } else {
                                list3 = null;
                            }
                            if (list != null) {
                                list4 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.e
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        return "OGA".equals(((ParkAccessInformation) obj).getParkType().h());
                                    }
                                }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                            } else {
                                list4 = null;
                            }
                            if (list2 == 0 && list2.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.f
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return EntitlementViewPager.EntitlementViewPagerAdapter.g((ParkAccessDetails) obj);
                                }
                            })) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (list3 != null) {
                                z7 = z6;
                                zAddIndividualGateUsage = list3.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.g
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        return EntitlementViewPager.EntitlementViewPagerAdapter.h((ParkAccessDetails) obj);
                                    }
                                });
                                if (list4 == null && list4.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.h
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        return EntitlementViewPager.EntitlementViewPagerAdapter.c((ParkAccessDetails) obj);
                                    }
                                })) {
                                    zAddIndividualGateUsage2 = true;
                                } else {
                                    zAddIndividualGateUsage2 = false;
                                }
                                entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                                string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                                if (z2) {
                                    string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                                }
                                if (z19) {
                                    if (zIsMainEntrancePass) {
                                        z19 = false;
                                    }
                                    if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY && !zIsParkHopperPlus && TicketsAndPassesDateUtils.isSameDate(ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate())) {
                                        str11 = string;
                                        entitlementCarouselString3 = entitlementCarouselString;
                                    } else if (ticketEntitlement.getUseCount() > 0) {
                                        String str18 = string;
                                        entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                        str11 = str18;
                                    } else {
                                        string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                        str11 = string;
                                        entitlementCarouselString3 = entitlementCarouselString;
                                    }
                                    config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                                    if (!y.b(config)) {
                                        config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                                    }
                                    if (y.b(config) && TicketsAndPassesDateUtils.getDate(this.time, ticketEntitlement.getFormattedDate()).after(TicketsAndPassesDateUtils.getDate(this.time, config))) {
                                        entitlementCarouselString4 = this.couchbaseResourceManager.getEntitlementCarouselString("temporaryExpiresDateLabel");
                                        str7 = "";
                                    } else {
                                        str7 = str11;
                                        entitlementCarouselString4 = entitlementCarouselString3;
                                    }
                                    if (z7) {
                                        LinearLayout linearLayout7 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                                        ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                        context = context3;
                                        charSequence2 = charSequence;
                                        str6 = str5;
                                        i7 = waterParkDaysRemaining;
                                        zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout7, list2, "THEME PARK");
                                        if (zAddIndividualGateUsage3 && i6 == 0) {
                                            z7 = zAddIndividualGateUsage3;
                                            i6 = useCount;
                                            i6 = useCount;
                                            charSequence3 = "[numDays]";
                                            z3 = false;
                                        } else {
                                            i6 = useCount;
                                            z7 = zAddIndividualGateUsage3;
                                            charSequence3 = "[numDays]";
                                        }
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                        context = context3;
                                        charSequence2 = charSequence;
                                        str6 = str5;
                                        i7 = waterParkDaysRemaining;
                                        if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                            if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                                if (i6 == EntitlementViewPager.NO_USAGE) {
                                                    i6 = useCount;
                                                    i6 = useCount;
                                                    charSequence3 = "[numDays]";
                                                    z3 = false;
                                                } else {
                                                    i6 = useCount;
                                                    ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                                }
                                            } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                                i6 = useCount;
                                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                            } else {
                                                charSequence3 = "[numDays]";
                                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                            }
                                            charSequence3 = "[numDays]";
                                        } else {
                                            i6 = useCount;
                                            i6 = useCount;
                                            charSequence3 = "[numDays]";
                                            z3 = false;
                                        }
                                    }
                                    if (zAddIndividualGateUsage) {
                                        i6 = useCount;
                                        charSequence4 = charSequence3;
                                        zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                                        if (zAddIndividualGateUsage && i6 == 0) {
                                            str12 = "";
                                            str13 = str12;
                                            charSequence3 = charSequence4;
                                            z4 = false;
                                        } else {
                                            str12 = "";
                                            str13 = str12;
                                            charSequence3 = charSequence4;
                                        }
                                    } else {
                                        i6 = useCount;
                                        z11 = zAddIndividualGateUsage;
                                        if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                            if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                                if (i6 != EntitlementViewPager.NO_USAGE) {
                                                    strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                                    strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                                }
                                            } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                                strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                                strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                            } else {
                                                strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                                strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                            }
                                            zAddIndividualGateUsage = z11;
                                            str12 = strReplace;
                                            str13 = strReplace2;
                                            z4 = true;
                                        }
                                        zAddIndividualGateUsage = z11;
                                        str12 = "";
                                        str13 = str12;
                                        z4 = false;
                                    }
                                    if (zAddIndividualGateUsage2) {
                                        zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                                        if (zAddIndividualGateUsage2 && i6 == 0) {
                                            z8 = false;
                                        } else {
                                            z8 = z5;
                                        }
                                    } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                        if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                            if (i6 == EntitlementViewPager.NO_USAGE) {
                                                z8 = false;
                                            } else {
                                                ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                            }
                                        } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                            ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                                        } else {
                                            ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                                        }
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                                    ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                                    TextView textView15 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                                    textView15.setTextColor(textView15.getContext().getColor(R.color.text_dark_blue));
                                    if (z4) {
                                        if (z3 || !z8) {
                                            ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                            ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                        } else {
                                            ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaLabel"));
                                            ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str13);
                                        }
                                    }
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                                    TextView textView16 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                                    textView16.setTextColor(textView16.getContext().getColor(R.color.text_dark_blue));
                                    if (z8) {
                                        ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                                        ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                                        ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                                        if (ogaUsageSkuLabel.isEmpty()) {
                                            if (ogaUsageProductInstanceLabel.isEmpty()) {
                                                ogaUsageSkuLabel = ogaUsageOgaLabel;
                                            } else {
                                                ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                            }
                                        }
                                        ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                                    }
                                    ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                                    TextView textView17 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                                    textView17.setTextColor(textView17.getContext().getColor(R.color.text_dark_blue));
                                    str8 = entitlementCarouselString4;
                                    z9 = z3;
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                    context = context3;
                                    charSequence2 = charSequence;
                                    str6 = str5;
                                    str7 = string;
                                    z8 = z5;
                                    str8 = entitlementCarouselString;
                                    z9 = z3;
                                }
                                if (isCertificate(entitlement)) {
                                    ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                                    ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                                    try {
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                        TextView textView18 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                                        textView18.setTextColor(textView18.getContext().getColor(R.color.text_dark_blue));
                                    }
                                    z8 = false;
                                    z4 = false;
                                    z7 = false;
                                    zAddIndividualGateUsage = false;
                                    zAddIndividualGateUsage2 = false;
                                }
                                entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                                String parkHoursValue = getParkHoursValue(entitlement);
                                if (!y.b(entitlementCarouselString2) || y.b(parkHoursValue)) {
                                    i4 = 0;
                                    i5 = 8;
                                    ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.parkHoursLabel.setText(entitlementCarouselString2);
                                    ticketsAndPassesEntitlementViewHolder2.parkHoursValue.setText(parkHoursValue);
                                    i4 = 0;
                                    ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(0);
                                    i5 = 8;
                                }
                                str9 = str8;
                                str10 = str7;
                                z10 = z7;
                            } else {
                                z7 = z6;
                            }
                            if (list4 == null) {
                                zAddIndividualGateUsage2 = false;
                            } else {
                                zAddIndividualGateUsage2 = false;
                            }
                            entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                            string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                            if (z2) {
                                string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                            }
                            if (z19) {
                                if (zIsMainEntrancePass) {
                                    z19 = false;
                                }
                                if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY) {
                                    if (ticketEntitlement.getUseCount() > 0) {
                                        String str19 = string;
                                        entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                        str11 = str19;
                                    } else {
                                        string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                        str11 = string;
                                        entitlementCarouselString3 = entitlementCarouselString;
                                    }
                                } else if (ticketEntitlement.getUseCount() > 0) {
                                    String str110 = string;
                                    entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                    str11 = str110;
                                } else {
                                    string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                    str11 = string;
                                    entitlementCarouselString3 = entitlementCarouselString;
                                }
                                config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                                if (!y.b(config)) {
                                    config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                                }
                                if (y.b(config)) {
                                    str7 = str11;
                                    entitlementCarouselString4 = entitlementCarouselString3;
                                } else {
                                    str7 = str11;
                                    entitlementCarouselString4 = entitlementCarouselString3;
                                }
                                if (z7) {
                                    LinearLayout linearLayout8 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                    context = context3;
                                    charSequence2 = charSequence;
                                    str6 = str5;
                                    i7 = waterParkDaysRemaining;
                                    zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout8, list2, "THEME PARK");
                                    if (zAddIndividualGateUsage3) {
                                    }
                                    i6 = useCount;
                                    z7 = zAddIndividualGateUsage3;
                                    charSequence3 = "[numDays]";
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                    context = context3;
                                    charSequence2 = charSequence;
                                    str6 = str5;
                                    i7 = waterParkDaysRemaining;
                                    if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                        if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                            if (i6 == EntitlementViewPager.NO_USAGE) {
                                                i6 = useCount;
                                                i6 = useCount;
                                                charSequence3 = "[numDays]";
                                                z3 = false;
                                            } else {
                                                i6 = useCount;
                                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                            }
                                        } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                            i6 = useCount;
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                        } else {
                                            charSequence3 = "[numDays]";
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                        }
                                        charSequence3 = "[numDays]";
                                    } else {
                                        i6 = useCount;
                                        i6 = useCount;
                                        charSequence3 = "[numDays]";
                                        z3 = false;
                                    }
                                }
                                if (zAddIndividualGateUsage) {
                                    i6 = useCount;
                                    charSequence4 = charSequence3;
                                    zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                                    if (zAddIndividualGateUsage) {
                                    }
                                    str12 = "";
                                    str13 = str12;
                                    charSequence3 = charSequence4;
                                } else {
                                    i6 = useCount;
                                    z11 = zAddIndividualGateUsage;
                                    if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                        if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                            if (i6 != EntitlementViewPager.NO_USAGE) {
                                                strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                                strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                            }
                                        } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                        } else {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                        }
                                        zAddIndividualGateUsage = z11;
                                        str12 = strReplace;
                                        str13 = strReplace2;
                                        z4 = true;
                                    }
                                    zAddIndividualGateUsage = z11;
                                    str12 = "";
                                    str13 = str12;
                                    z4 = false;
                                }
                                if (zAddIndividualGateUsage2) {
                                    zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                                    if (zAddIndividualGateUsage2) {
                                    }
                                    z8 = z5;
                                } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 == EntitlementViewPager.NO_USAGE) {
                                            z8 = false;
                                        } else {
                                            ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                        }
                                    } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                                    }
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                                TextView textView19 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                                textView19.setTextColor(textView19.getContext().getColor(R.color.text_dark_blue));
                                if (z4) {
                                    if (z3) {
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                    }
                                }
                                ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                                TextView textView110 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                                textView110.setTextColor(textView110.getContext().getColor(R.color.text_dark_blue));
                                if (z8) {
                                    ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                                    ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                                    ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                                    if (ogaUsageSkuLabel.isEmpty()) {
                                        if (ogaUsageProductInstanceLabel.isEmpty()) {
                                            ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                        } else {
                                            ogaUsageSkuLabel = ogaUsageOgaLabel;
                                        }
                                    }
                                    ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                                }
                                ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                                TextView textView111 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                                textView111.setTextColor(textView111.getContext().getColor(R.color.text_dark_blue));
                                str8 = entitlementCarouselString4;
                                z9 = z3;
                            } else {
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                str7 = string;
                                z8 = z5;
                                str8 = entitlementCarouselString;
                                z9 = z3;
                            }
                            if (isCertificate(entitlement)) {
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                                z8 = false;
                                z4 = false;
                                z7 = false;
                                zAddIndividualGateUsage = false;
                                zAddIndividualGateUsage2 = false;
                            }
                            entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                            String parkHoursValue2 = getParkHoursValue(entitlement);
                            if (y.b(entitlementCarouselString2)) {
                                i4 = 0;
                                i5 = 8;
                                ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                            } else {
                                i4 = 0;
                                i5 = 8;
                                ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                            }
                            str9 = str8;
                            str10 = str7;
                            z10 = z7;
                        } else {
                            i3 = EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                        }
                        if (waterParkDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (ogaDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        parkAccessInformation = ticketEntitlement.getParkAccessInformation();
                        if (parkAccessInformation != null) {
                            list = parkAccessInformation;
                            list2 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.c
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return "THEME PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                                }
                            }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                        } else {
                            list = parkAccessInformation;
                            list2 = null;
                        }
                        if (list != null) {
                            list3 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.d
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return "WATER PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                                }
                            }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                        } else {
                            list3 = null;
                        }
                        if (list != null) {
                            list4 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.e
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return "OGA".equals(((ParkAccessInformation) obj).getParkType().h());
                                }
                            }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                        } else {
                            list4 = null;
                        }
                        if (list2 == 0) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (list3 != null) {
                            z7 = z6;
                            if (list3.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.g
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return EntitlementViewPager.EntitlementViewPagerAdapter.h((ParkAccessDetails) obj);
                                }
                            })) {
                            }
                            if (list4 == null) {
                                zAddIndividualGateUsage2 = false;
                            } else {
                                zAddIndividualGateUsage2 = false;
                            }
                            entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                            string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                            if (z2) {
                                string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                            }
                            if (z19) {
                                if (zIsMainEntrancePass) {
                                    z19 = false;
                                }
                                if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY) {
                                    if (ticketEntitlement.getUseCount() > 0) {
                                        String str111 = string;
                                        entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                        str11 = str111;
                                    } else {
                                        string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                        str11 = string;
                                        entitlementCarouselString3 = entitlementCarouselString;
                                    }
                                } else if (ticketEntitlement.getUseCount() > 0) {
                                    String str112 = string;
                                    entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                    str11 = str112;
                                } else {
                                    string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                    str11 = string;
                                    entitlementCarouselString3 = entitlementCarouselString;
                                }
                                config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                                if (!y.b(config)) {
                                    config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                                }
                                if (y.b(config)) {
                                    str7 = str11;
                                    entitlementCarouselString4 = entitlementCarouselString3;
                                } else {
                                    str7 = str11;
                                    entitlementCarouselString4 = entitlementCarouselString3;
                                }
                                if (z7) {
                                    LinearLayout linearLayout9 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                    context = context3;
                                    charSequence2 = charSequence;
                                    str6 = str5;
                                    i7 = waterParkDaysRemaining;
                                    zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout9, list2, "THEME PARK");
                                    if (zAddIndividualGateUsage3) {
                                    }
                                    i6 = useCount;
                                    z7 = zAddIndividualGateUsage3;
                                    charSequence3 = "[numDays]";
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                    context = context3;
                                    charSequence2 = charSequence;
                                    str6 = str5;
                                    i7 = waterParkDaysRemaining;
                                    if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                        if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                            if (i6 == EntitlementViewPager.NO_USAGE) {
                                                i6 = useCount;
                                                i6 = useCount;
                                                charSequence3 = "[numDays]";
                                                z3 = false;
                                            } else {
                                                i6 = useCount;
                                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                            }
                                        } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                            i6 = useCount;
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                        } else {
                                            charSequence3 = "[numDays]";
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                        }
                                        charSequence3 = "[numDays]";
                                    } else {
                                        i6 = useCount;
                                        i6 = useCount;
                                        charSequence3 = "[numDays]";
                                        z3 = false;
                                    }
                                }
                                if (zAddIndividualGateUsage) {
                                    i6 = useCount;
                                    charSequence4 = charSequence3;
                                    zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                                    if (zAddIndividualGateUsage) {
                                    }
                                    str12 = "";
                                    str13 = str12;
                                    charSequence3 = charSequence4;
                                } else {
                                    i6 = useCount;
                                    z11 = zAddIndividualGateUsage;
                                    if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                        if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                            if (i6 != EntitlementViewPager.NO_USAGE) {
                                                strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                                strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                            }
                                        } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                        } else {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                        }
                                        zAddIndividualGateUsage = z11;
                                        str12 = strReplace;
                                        str13 = strReplace2;
                                        z4 = true;
                                    }
                                    zAddIndividualGateUsage = z11;
                                    str12 = "";
                                    str13 = str12;
                                    z4 = false;
                                }
                                if (zAddIndividualGateUsage2) {
                                    zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                                    if (zAddIndividualGateUsage2) {
                                    }
                                    z8 = z5;
                                } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 == EntitlementViewPager.NO_USAGE) {
                                            z8 = false;
                                        } else {
                                            ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                        }
                                    } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                                    }
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                                TextView textView112 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                                textView112.setTextColor(textView112.getContext().getColor(R.color.text_dark_blue));
                                if (z4) {
                                    if (z3) {
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                    }
                                }
                                ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                                TextView textView113 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                                textView113.setTextColor(textView113.getContext().getColor(R.color.text_dark_blue));
                                if (z8) {
                                    ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                                    ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                                    ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                                    if (ogaUsageSkuLabel.isEmpty()) {
                                        if (ogaUsageProductInstanceLabel.isEmpty()) {
                                            ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                        } else {
                                            ogaUsageSkuLabel = ogaUsageOgaLabel;
                                        }
                                    }
                                    ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                                }
                                ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                                TextView textView114 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                                textView114.setTextColor(textView114.getContext().getColor(R.color.text_dark_blue));
                                str8 = entitlementCarouselString4;
                                z9 = z3;
                            } else {
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                str7 = string;
                                z8 = z5;
                                str8 = entitlementCarouselString;
                                z9 = z3;
                            }
                            if (isCertificate(entitlement)) {
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                                z8 = false;
                                z4 = false;
                                z7 = false;
                                zAddIndividualGateUsage = false;
                                zAddIndividualGateUsage2 = false;
                            }
                            entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                            String parkHoursValue3 = getParkHoursValue(entitlement);
                            if (y.b(entitlementCarouselString2)) {
                                i4 = 0;
                                i5 = 8;
                                ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                            } else {
                                i4 = 0;
                                i5 = 8;
                                ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                            }
                            str9 = str8;
                            str10 = str7;
                            z10 = z7;
                        } else {
                            z7 = z6;
                        }
                        if (list4 == null) {
                            zAddIndividualGateUsage2 = false;
                        } else {
                            zAddIndividualGateUsage2 = false;
                        }
                        entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                        string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                        if (z2) {
                            string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                        }
                        if (z19) {
                            if (zIsMainEntrancePass) {
                                z19 = false;
                            }
                            if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY) {
                                if (ticketEntitlement.getUseCount() > 0) {
                                    String str113 = string;
                                    entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                    str11 = str113;
                                } else {
                                    string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                    str11 = string;
                                    entitlementCarouselString3 = entitlementCarouselString;
                                }
                            } else if (ticketEntitlement.getUseCount() > 0) {
                                String str114 = string;
                                entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                str11 = str114;
                            } else {
                                string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                str11 = string;
                                entitlementCarouselString3 = entitlementCarouselString;
                            }
                            config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                            if (!y.b(config)) {
                                config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                            }
                            if (y.b(config)) {
                                str7 = str11;
                                entitlementCarouselString4 = entitlementCarouselString3;
                            } else {
                                str7 = str11;
                                entitlementCarouselString4 = entitlementCarouselString3;
                            }
                            if (z7) {
                                LinearLayout linearLayout10 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                i7 = waterParkDaysRemaining;
                                zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout10, list2, "THEME PARK");
                                if (zAddIndividualGateUsage3) {
                                }
                                i6 = useCount;
                                z7 = zAddIndividualGateUsage3;
                                charSequence3 = "[numDays]";
                            } else {
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                i7 = waterParkDaysRemaining;
                                if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 == EntitlementViewPager.NO_USAGE) {
                                            i6 = useCount;
                                            i6 = useCount;
                                            charSequence3 = "[numDays]";
                                            z3 = false;
                                        } else {
                                            i6 = useCount;
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                        }
                                    } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                        i6 = useCount;
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                    } else {
                                        charSequence3 = "[numDays]";
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                    }
                                    charSequence3 = "[numDays]";
                                } else {
                                    i6 = useCount;
                                    i6 = useCount;
                                    charSequence3 = "[numDays]";
                                    z3 = false;
                                }
                            }
                            if (zAddIndividualGateUsage) {
                                i6 = useCount;
                                charSequence4 = charSequence3;
                                zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                                if (zAddIndividualGateUsage) {
                                }
                                str12 = "";
                                str13 = str12;
                                charSequence3 = charSequence4;
                            } else {
                                i6 = useCount;
                                z11 = zAddIndividualGateUsage;
                                if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 != EntitlementViewPager.NO_USAGE) {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                        }
                                    } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                        strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                        strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                    } else {
                                        strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                        strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                    }
                                    zAddIndividualGateUsage = z11;
                                    str12 = strReplace;
                                    str13 = strReplace2;
                                    z4 = true;
                                }
                                zAddIndividualGateUsage = z11;
                                str12 = "";
                                str13 = str12;
                                z4 = false;
                            }
                            if (zAddIndividualGateUsage2) {
                                zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                                if (zAddIndividualGateUsage2) {
                                }
                                z8 = z5;
                            } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                    if (i6 == EntitlementViewPager.NO_USAGE) {
                                        z8 = false;
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                    }
                                } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                    ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                                }
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                            TextView textView115 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                            textView115.setTextColor(textView115.getContext().getColor(R.color.text_dark_blue));
                            if (z4) {
                                if (z3) {
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                }
                            }
                            ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                            TextView textView116 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                            textView116.setTextColor(textView116.getContext().getColor(R.color.text_dark_blue));
                            if (z8) {
                                ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                                ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                                ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                                if (ogaUsageSkuLabel.isEmpty()) {
                                    if (ogaUsageProductInstanceLabel.isEmpty()) {
                                        ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                    } else {
                                        ogaUsageSkuLabel = ogaUsageOgaLabel;
                                    }
                                }
                                ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                            }
                            ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                            TextView textView117 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                            textView117.setTextColor(textView117.getContext().getColor(R.color.text_dark_blue));
                            str8 = entitlementCarouselString4;
                            z9 = z3;
                        } else {
                            ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                            context = context3;
                            charSequence2 = charSequence;
                            str6 = str5;
                            str7 = string;
                            z8 = z5;
                            str8 = entitlementCarouselString;
                            z9 = z3;
                        }
                        if (isCertificate(entitlement)) {
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                            z8 = false;
                            z4 = false;
                            z7 = false;
                            zAddIndividualGateUsage = false;
                            zAddIndividualGateUsage2 = false;
                        }
                        entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                        String parkHoursValue4 = getParkHoursValue(entitlement);
                        if (y.b(entitlementCarouselString2)) {
                            i4 = 0;
                            i5 = 8;
                            ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                        } else {
                            i4 = 0;
                            i5 = 8;
                            ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                        }
                        str9 = str8;
                        str10 = str7;
                        z10 = z7;
                    }
                    if (z10) {
                        ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesThemeParkValidDaysRemaining.setVisibility(i4);
                        ticketsAndPassesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(i5);
                    } else {
                        ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesThemeParkValidDaysRemaining.setVisibility(i5);
                        ticketsAndPassesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(((isInHideTicketUsage(entitlement) && z9) || isCertificate(entitlement)) ? 0 : 8);
                    }
                    if (zAddIndividualGateUsage) {
                        ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining.setVisibility(0);
                        ticketsAndPassesEntitlementViewHolder2.layoutWpsOgaValidVisitsRemaining.setVisibility(8);
                    } else {
                        ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining.setVisibility(8);
                        LinearLayout linearLayout11 = ticketsAndPassesEntitlementViewHolder2.layoutWpsOgaValidVisitsRemaining;
                        if (isInHideTicketUsage(entitlement) && z4) {
                            i8 = 0;
                        } else {
                            i8 = 8;
                        }
                        linearLayout11.setVisibility(i8);
                    }
                    if (zAddIndividualGateUsage2) {
                        ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining.setVisibility(0);
                        ticketsAndPassesEntitlementViewHolder2.layoutOgaValidVisitsRemaining.setVisibility(8);
                    } else {
                        ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining.setVisibility(8);
                        LinearLayout linearLayout12 = ticketsAndPassesEntitlementViewHolder2.layoutOgaValidVisitsRemaining;
                        if (isInHideTicketUsage(entitlement) && z8 && (!z9 || !z4)) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        linearLayout12.setVisibility(i9);
                    }
                    LinearLayout linearLayout13 = ticketsAndPassesEntitlementViewHolder2.layoutValidTicketDates;
                    if (z19 || ticketEntitlement.isValidDatesHidden()) {
                        i10 = 8;
                    } else {
                        i10 = 0;
                    }
                    linearLayout13.setVisibility(i10);
                    TextView textView20 = ticketsAndPassesEntitlementViewHolder2.barcodeValidDate;
                    if (y.b(str10)) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                    textView20.setVisibility(i11);
                    TextView textView21 = ticketsAndPassesEntitlementViewHolder2.seeImportantDetails;
                    if (CollectionUtils.isEmpty(ticketEntitlement.getTicketPolicyItems()) && ticketEntitlement.isValidDatesHidden() && !y.b(entitlementCarouselString9)) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    textView21.setVisibility(i12);
                    entitlementId = ticketEntitlement.getEntitlementId();
                    str3 = str10;
                    str4 = str9;
                } else {
                    str5 = entitlementCarouselString7;
                    charSequence = TicketsAndPassesStringUtils.VALID_NEW_LINE;
                }
                z2 = z20;
                if (ticketEntitlement.getDaysRemaining() == EntitlementViewPager.INVALID_DAYS_REMAINING) {
                    daysRemaining = ticketEntitlement.getDaysRemaining();
                } else {
                    daysRemaining = ticketEntitlement.getDaysRemaining();
                }
                waterParkDaysRemaining = ticketEntitlement.getWaterParkDaysRemaining();
                ogaDaysRemaining = ticketEntitlement.getOgaDaysRemaining();
                if (this.disneyThemePark == DisneyThemePark.DLR) {
                    string2 = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                    if (z2) {
                        string2 = "";
                        entitlementCarouselString5 = string2;
                        z9 = false;
                    } else {
                        entitlementCarouselString5 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                        if (daysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                            if (useCount == EntitlementViewPager.NO_USAGE) {
                                z9 = false;
                            } else {
                                ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("noDays"));
                            }
                        } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                            ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("oneDay"));
                        } else {
                            ticketsAndPassesEntitlementViewHolder.themeParksLabel.setText(String.format(this.couchbaseResourceManager.getEntitlementCarouselString("daysFormatter").replace("{{numDays}}", "%s"), Integer.valueOf(daysRemaining)));
                        }
                        ticketsAndPassesEntitlementViewHolder.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("daysRemainingLabel"));
                    }
                    ticketsAndPassesEntitlementViewHolder.layoutWpsOgaValidVisitsRemaining.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.layoutOgaValidVisitsRemaining.setVisibility(8);
                    ticketsAndPassesEntitlementViewHolder.layoutParkHours.setVisibility(8);
                    str10 = string2;
                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                    str9 = entitlementCarouselString5;
                    i5 = 8;
                    context = context3;
                    i4 = 0;
                    z8 = false;
                    z10 = false;
                    z4 = false;
                    zAddIndividualGateUsage = false;
                    zAddIndividualGateUsage2 = false;
                    entitlement = entitlement;
                } else {
                    boolean zIsParkHopperPlus2 = ticketEntitlement.isParkHopperPlus();
                    zIsMainEntrancePass = ticketEntitlement.isMainEntrancePass();
                    if (daysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                        i3 = EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                        if (daysRemaining <= EntitlementViewPager.MAXIMUM_DAYS_REMAINING) {
                        }
                        if (waterParkDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (ogaDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        parkAccessInformation = ticketEntitlement.getParkAccessInformation();
                        if (parkAccessInformation != null) {
                            list = parkAccessInformation;
                            list2 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.c
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return "THEME PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                                }
                            }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                        } else {
                            list = parkAccessInformation;
                            list2 = null;
                        }
                        if (list != null) {
                            list3 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.d
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return "WATER PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                                }
                            }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                        } else {
                            list3 = null;
                        }
                        if (list != null) {
                            list4 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.e
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return "OGA".equals(((ParkAccessInformation) obj).getParkType().h());
                                }
                            }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                        } else {
                            list4 = null;
                        }
                        if (list2 == 0) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (list3 != null) {
                            z7 = z6;
                            if (list3.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.g
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return EntitlementViewPager.EntitlementViewPagerAdapter.h((ParkAccessDetails) obj);
                                }
                            })) {
                            }
                            if (list4 == null) {
                                zAddIndividualGateUsage2 = false;
                            } else {
                                zAddIndividualGateUsage2 = false;
                            }
                            entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                            string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                            if (z2) {
                                string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                            }
                            if (z19) {
                                if (zIsMainEntrancePass) {
                                    z19 = false;
                                }
                                if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY) {
                                    if (ticketEntitlement.getUseCount() > 0) {
                                        String str115 = string;
                                        entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                        str11 = str115;
                                    } else {
                                        string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                        str11 = string;
                                        entitlementCarouselString3 = entitlementCarouselString;
                                    }
                                } else if (ticketEntitlement.getUseCount() > 0) {
                                    String str116 = string;
                                    entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                    str11 = str116;
                                } else {
                                    string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                    str11 = string;
                                    entitlementCarouselString3 = entitlementCarouselString;
                                }
                                config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                                if (!y.b(config)) {
                                    config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                                }
                                if (y.b(config)) {
                                    str7 = str11;
                                    entitlementCarouselString4 = entitlementCarouselString3;
                                } else {
                                    str7 = str11;
                                    entitlementCarouselString4 = entitlementCarouselString3;
                                }
                                if (z7) {
                                    LinearLayout linearLayout14 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                    context = context3;
                                    charSequence2 = charSequence;
                                    str6 = str5;
                                    i7 = waterParkDaysRemaining;
                                    zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout14, list2, "THEME PARK");
                                    if (zAddIndividualGateUsage3) {
                                    }
                                    i6 = useCount;
                                    z7 = zAddIndividualGateUsage3;
                                    charSequence3 = "[numDays]";
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                    context = context3;
                                    charSequence2 = charSequence;
                                    str6 = str5;
                                    i7 = waterParkDaysRemaining;
                                    if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                        if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                            if (i6 == EntitlementViewPager.NO_USAGE) {
                                                i6 = useCount;
                                                i6 = useCount;
                                                charSequence3 = "[numDays]";
                                                z3 = false;
                                            } else {
                                                i6 = useCount;
                                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                            }
                                        } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                            i6 = useCount;
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                        } else {
                                            charSequence3 = "[numDays]";
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                        }
                                        charSequence3 = "[numDays]";
                                    } else {
                                        i6 = useCount;
                                        i6 = useCount;
                                        charSequence3 = "[numDays]";
                                        z3 = false;
                                    }
                                }
                                if (zAddIndividualGateUsage) {
                                    i6 = useCount;
                                    charSequence4 = charSequence3;
                                    zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                                    if (zAddIndividualGateUsage) {
                                    }
                                    str12 = "";
                                    str13 = str12;
                                    charSequence3 = charSequence4;
                                } else {
                                    i6 = useCount;
                                    z11 = zAddIndividualGateUsage;
                                    if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                        if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                            if (i6 != EntitlementViewPager.NO_USAGE) {
                                                strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                                strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                            }
                                        } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                        } else {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                        }
                                        zAddIndividualGateUsage = z11;
                                        str12 = strReplace;
                                        str13 = strReplace2;
                                        z4 = true;
                                    }
                                    zAddIndividualGateUsage = z11;
                                    str12 = "";
                                    str13 = str12;
                                    z4 = false;
                                }
                                if (zAddIndividualGateUsage2) {
                                    zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                                    if (zAddIndividualGateUsage2) {
                                    }
                                    z8 = z5;
                                } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 == EntitlementViewPager.NO_USAGE) {
                                            z8 = false;
                                        } else {
                                            ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                        }
                                    } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                                    }
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                                TextView textView118 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                                textView118.setTextColor(textView118.getContext().getColor(R.color.text_dark_blue));
                                if (z4) {
                                    if (z3) {
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                        ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                    }
                                }
                                ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                                TextView textView119 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                                textView119.setTextColor(textView119.getContext().getColor(R.color.text_dark_blue));
                                if (z8) {
                                    ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                                    ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                                    ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                                    if (ogaUsageSkuLabel.isEmpty()) {
                                        if (ogaUsageProductInstanceLabel.isEmpty()) {
                                            ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                        } else {
                                            ogaUsageSkuLabel = ogaUsageOgaLabel;
                                        }
                                    }
                                    ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                                }
                                ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                                TextView textView1110 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                                textView1110.setTextColor(textView1110.getContext().getColor(R.color.text_dark_blue));
                                str8 = entitlementCarouselString4;
                                z9 = z3;
                            } else {
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                str7 = string;
                                z8 = z5;
                                str8 = entitlementCarouselString;
                                z9 = z3;
                            }
                            if (isCertificate(entitlement)) {
                                ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                                ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                                z8 = false;
                                z4 = false;
                                z7 = false;
                                zAddIndividualGateUsage = false;
                                zAddIndividualGateUsage2 = false;
                            }
                            entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                            String parkHoursValue5 = getParkHoursValue(entitlement);
                            if (y.b(entitlementCarouselString2)) {
                                i4 = 0;
                                i5 = 8;
                                ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                            } else {
                                i4 = 0;
                                i5 = 8;
                                ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                            }
                            str9 = str8;
                            str10 = str7;
                            z10 = z7;
                        } else {
                            z7 = z6;
                        }
                        if (list4 == null) {
                            zAddIndividualGateUsage2 = false;
                        } else {
                            zAddIndividualGateUsage2 = false;
                        }
                        entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                        string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                        if (z2) {
                            string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                        }
                        if (z19) {
                            if (zIsMainEntrancePass) {
                                z19 = false;
                            }
                            if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY) {
                                if (ticketEntitlement.getUseCount() > 0) {
                                    String str117 = string;
                                    entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                    str11 = str117;
                                } else {
                                    string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                    str11 = string;
                                    entitlementCarouselString3 = entitlementCarouselString;
                                }
                            } else if (ticketEntitlement.getUseCount() > 0) {
                                String str118 = string;
                                entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                str11 = str118;
                            } else {
                                string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                str11 = string;
                                entitlementCarouselString3 = entitlementCarouselString;
                            }
                            config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                            if (!y.b(config)) {
                                config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                            }
                            if (y.b(config)) {
                                str7 = str11;
                                entitlementCarouselString4 = entitlementCarouselString3;
                            } else {
                                str7 = str11;
                                entitlementCarouselString4 = entitlementCarouselString3;
                            }
                            if (z7) {
                                LinearLayout linearLayout15 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                i7 = waterParkDaysRemaining;
                                zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout15, list2, "THEME PARK");
                                if (zAddIndividualGateUsage3) {
                                }
                                i6 = useCount;
                                z7 = zAddIndividualGateUsage3;
                                charSequence3 = "[numDays]";
                            } else {
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                i7 = waterParkDaysRemaining;
                                if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 == EntitlementViewPager.NO_USAGE) {
                                            i6 = useCount;
                                            i6 = useCount;
                                            charSequence3 = "[numDays]";
                                            z3 = false;
                                        } else {
                                            i6 = useCount;
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                        }
                                    } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                        i6 = useCount;
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                    } else {
                                        charSequence3 = "[numDays]";
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                    }
                                    charSequence3 = "[numDays]";
                                } else {
                                    i6 = useCount;
                                    i6 = useCount;
                                    charSequence3 = "[numDays]";
                                    z3 = false;
                                }
                            }
                            if (zAddIndividualGateUsage) {
                                i6 = useCount;
                                charSequence4 = charSequence3;
                                zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                                if (zAddIndividualGateUsage) {
                                }
                                str12 = "";
                                str13 = str12;
                                charSequence3 = charSequence4;
                            } else {
                                i6 = useCount;
                                z11 = zAddIndividualGateUsage;
                                if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 != EntitlementViewPager.NO_USAGE) {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                        }
                                    } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                        strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                        strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                    } else {
                                        strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                        strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                    }
                                    zAddIndividualGateUsage = z11;
                                    str12 = strReplace;
                                    str13 = strReplace2;
                                    z4 = true;
                                }
                                zAddIndividualGateUsage = z11;
                                str12 = "";
                                str13 = str12;
                                z4 = false;
                            }
                            if (zAddIndividualGateUsage2) {
                                zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                                if (zAddIndividualGateUsage2) {
                                }
                                z8 = z5;
                            } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                    if (i6 == EntitlementViewPager.NO_USAGE) {
                                        z8 = false;
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                    }
                                } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                    ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                                }
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                            TextView textView1111 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                            textView1111.setTextColor(textView1111.getContext().getColor(R.color.text_dark_blue));
                            if (z4) {
                                if (z3) {
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                }
                            }
                            ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                            TextView textView1112 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                            textView1112.setTextColor(textView1112.getContext().getColor(R.color.text_dark_blue));
                            if (z8) {
                                ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                                ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                                ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                                if (ogaUsageSkuLabel.isEmpty()) {
                                    if (ogaUsageProductInstanceLabel.isEmpty()) {
                                        ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                    } else {
                                        ogaUsageSkuLabel = ogaUsageOgaLabel;
                                    }
                                }
                                ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                            }
                            ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                            TextView textView1113 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                            textView1113.setTextColor(textView1113.getContext().getColor(R.color.text_dark_blue));
                            str8 = entitlementCarouselString4;
                            z9 = z3;
                        } else {
                            ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                            context = context3;
                            charSequence2 = charSequence;
                            str6 = str5;
                            str7 = string;
                            z8 = z5;
                            str8 = entitlementCarouselString;
                            z9 = z3;
                        }
                        if (isCertificate(entitlement)) {
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                            z8 = false;
                            z4 = false;
                            z7 = false;
                            zAddIndividualGateUsage = false;
                            zAddIndividualGateUsage2 = false;
                        }
                        entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                        String parkHoursValue6 = getParkHoursValue(entitlement);
                        if (y.b(entitlementCarouselString2)) {
                            i4 = 0;
                            i5 = 8;
                            ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                        } else {
                            i4 = 0;
                            i5 = 8;
                            ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                        }
                        str9 = str8;
                        str10 = str7;
                        z10 = z7;
                    } else {
                        i3 = EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
                    }
                    if (waterParkDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if (ogaDaysRemaining >= EntitlementViewPager.NO_DAYS_REMAINING) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    parkAccessInformation = ticketEntitlement.getParkAccessInformation();
                    if (parkAccessInformation != null) {
                        list = parkAccessInformation;
                        list2 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.c
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return "THEME PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                            }
                        }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                    } else {
                        list = parkAccessInformation;
                        list2 = null;
                    }
                    if (list != null) {
                        list3 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.d
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return "WATER PARK".equals(((ParkAccessInformation) obj).getParkType().h());
                            }
                        }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                    } else {
                        list3 = null;
                    }
                    if (list != null) {
                        list4 = (List) ((ParkAccessInformation) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.e
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return "OGA".equals(((ParkAccessInformation) obj).getParkType().h());
                            }
                        }).findFirst().orElse(new ParkAccessInformation())).getParkAccessDetails().h();
                    } else {
                        list4 = null;
                    }
                    if (list2 == 0) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (list3 != null) {
                        z7 = z6;
                        if (list3.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.g
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return EntitlementViewPager.EntitlementViewPagerAdapter.h((ParkAccessDetails) obj);
                            }
                        })) {
                        }
                        if (list4 == null) {
                            zAddIndividualGateUsage2 = false;
                        } else {
                            zAddIndividualGateUsage2 = false;
                        }
                        entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                        string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                        if (z2) {
                            string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                        }
                        if (z19) {
                            if (zIsMainEntrancePass) {
                                z19 = false;
                            }
                            if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY) {
                                if (ticketEntitlement.getUseCount() > 0) {
                                    String str119 = string;
                                    entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                    str11 = str119;
                                } else {
                                    string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                    str11 = string;
                                    entitlementCarouselString3 = entitlementCarouselString;
                                }
                            } else if (ticketEntitlement.getUseCount() > 0) {
                                String str1110 = string;
                                entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                str11 = str1110;
                            } else {
                                string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                str11 = string;
                                entitlementCarouselString3 = entitlementCarouselString;
                            }
                            config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                            if (!y.b(config)) {
                                config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                            }
                            if (y.b(config)) {
                                str7 = str11;
                                entitlementCarouselString4 = entitlementCarouselString3;
                            } else {
                                str7 = str11;
                                entitlementCarouselString4 = entitlementCarouselString3;
                            }
                            if (z7) {
                                LinearLayout linearLayout16 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                i7 = waterParkDaysRemaining;
                                zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout16, list2, "THEME PARK");
                                if (zAddIndividualGateUsage3) {
                                }
                                i6 = useCount;
                                z7 = zAddIndividualGateUsage3;
                                charSequence3 = "[numDays]";
                            } else {
                                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                                context = context3;
                                charSequence2 = charSequence;
                                str6 = str5;
                                i7 = waterParkDaysRemaining;
                                if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 == EntitlementViewPager.NO_USAGE) {
                                            i6 = useCount;
                                            i6 = useCount;
                                            charSequence3 = "[numDays]";
                                            z3 = false;
                                        } else {
                                            i6 = useCount;
                                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                        }
                                    } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                        i6 = useCount;
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                    } else {
                                        charSequence3 = "[numDays]";
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                    }
                                    charSequence3 = "[numDays]";
                                } else {
                                    i6 = useCount;
                                    i6 = useCount;
                                    charSequence3 = "[numDays]";
                                    z3 = false;
                                }
                            }
                            if (zAddIndividualGateUsage) {
                                i6 = useCount;
                                charSequence4 = charSequence3;
                                zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                                if (zAddIndividualGateUsage) {
                                }
                                str12 = "";
                                str13 = str12;
                                charSequence3 = charSequence4;
                            } else {
                                i6 = useCount;
                                z11 = zAddIndividualGateUsage;
                                if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                    if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                        if (i6 != EntitlementViewPager.NO_USAGE) {
                                            strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                            strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                        }
                                    } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                        strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                        strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                    } else {
                                        strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                        strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                    }
                                    zAddIndividualGateUsage = z11;
                                    str12 = strReplace;
                                    str13 = strReplace2;
                                    z4 = true;
                                }
                                zAddIndividualGateUsage = z11;
                                str12 = "";
                                str13 = str12;
                                z4 = false;
                            }
                            if (zAddIndividualGateUsage2) {
                                zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                                if (zAddIndividualGateUsage2) {
                                }
                                z8 = z5;
                            } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                    if (i6 == EntitlementViewPager.NO_USAGE) {
                                        z8 = false;
                                    } else {
                                        ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                    }
                                } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                    ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                                }
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                            TextView textView1114 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                            textView1114.setTextColor(textView1114.getContext().getColor(R.color.text_dark_blue));
                            if (z4) {
                                if (z3) {
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                    ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                                }
                            }
                            ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                            TextView textView1115 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                            textView1115.setTextColor(textView1115.getContext().getColor(R.color.text_dark_blue));
                            if (z8) {
                                ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                                ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                                ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                                if (ogaUsageSkuLabel.isEmpty()) {
                                    if (ogaUsageProductInstanceLabel.isEmpty()) {
                                        ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                    } else {
                                        ogaUsageSkuLabel = ogaUsageOgaLabel;
                                    }
                                }
                                ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                            }
                            ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                            TextView textView1116 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                            textView1116.setTextColor(textView1116.getContext().getColor(R.color.text_dark_blue));
                            str8 = entitlementCarouselString4;
                            z9 = z3;
                        } else {
                            ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                            context = context3;
                            charSequence2 = charSequence;
                            str6 = str5;
                            str7 = string;
                            z8 = z5;
                            str8 = entitlementCarouselString;
                            z9 = z3;
                        }
                        if (isCertificate(entitlement)) {
                            ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                            ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                            z8 = false;
                            z4 = false;
                            z7 = false;
                            zAddIndividualGateUsage = false;
                            zAddIndividualGateUsage2 = false;
                        }
                        entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                        String parkHoursValue7 = getParkHoursValue(entitlement);
                        if (y.b(entitlementCarouselString2)) {
                            i4 = 0;
                            i5 = 8;
                            ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                        } else {
                            i4 = 0;
                            i5 = 8;
                            ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                        }
                        str9 = str8;
                        str10 = str7;
                        z10 = z7;
                    } else {
                        z7 = z6;
                    }
                    if (list4 == null) {
                        zAddIndividualGateUsage2 = false;
                    } else {
                        zAddIndividualGateUsage2 = false;
                    }
                    entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("validDateLabel");
                    string = context3.getResources().getString(R.string.tnp_validity_end_date_format, ticketEntitlement.getFormattedDate());
                    if (z2) {
                        string = context3.getResources().getString(R.string.tnp_validity_start_date_format, ticketEntitlement.getFormattedStartDate());
                    }
                    if (z19) {
                        if (zIsMainEntrancePass) {
                            z19 = false;
                        }
                        if (ticketEntitlement.getNumberOfDays() > EntitlementViewPager.SINGLE_DAY) {
                            if (ticketEntitlement.getUseCount() > 0) {
                                String str1111 = string;
                                entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                                str11 = str1111;
                            } else {
                                string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                                str11 = string;
                                entitlementCarouselString3 = entitlementCarouselString;
                            }
                        } else if (ticketEntitlement.getUseCount() > 0) {
                            String str1112 = string;
                            entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("validThroughLabel");
                            str11 = str1112;
                        } else {
                            string = String.format(this.couchbaseResourceManager.getEntitlementCarouselString("validRangeFormatter").replace("{{startDate}}", "%1s").replace("{{endDate}}", "%2s"), ticketEntitlement.getFormattedStartDate(), ticketEntitlement.getFormattedDate());
                            str11 = string;
                            entitlementCarouselString3 = entitlementCarouselString;
                        }
                        config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                        if (!y.b(config)) {
                            config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                        }
                        if (y.b(config)) {
                            str7 = str11;
                            entitlementCarouselString4 = entitlementCarouselString3;
                        } else {
                            str7 = str11;
                            entitlementCarouselString4 = entitlementCarouselString3;
                        }
                        if (z7) {
                            LinearLayout linearLayout17 = ticketsAndPassesEntitlementViewHolder.layoutIndividualGatesThemeParkValidDaysRemaining;
                            ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                            context = context3;
                            charSequence2 = charSequence;
                            str6 = str5;
                            i7 = waterParkDaysRemaining;
                            zAddIndividualGateUsage3 = addIndividualGateUsage(context, z7, i6, linearLayout17, list2, "THEME PARK");
                            if (zAddIndividualGateUsage3) {
                            }
                            i6 = useCount;
                            z7 = zAddIndividualGateUsage3;
                            charSequence3 = "[numDays]";
                        } else {
                            ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                            context = context3;
                            charSequence2 = charSequence;
                            str6 = str5;
                            i7 = waterParkDaysRemaining;
                            if (daysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                if (daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                    if (i6 == EntitlementViewPager.NO_USAGE) {
                                        i6 = useCount;
                                        i6 = useCount;
                                        charSequence3 = "[numDays]";
                                        z3 = false;
                                    } else {
                                        i6 = useCount;
                                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkNoDaysRemainingLabel"));
                                    }
                                } else if (daysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                    i6 = useCount;
                                    ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDayRemainingLabel"));
                                } else {
                                    charSequence3 = "[numDays]";
                                    ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParkDaysRemainingLabel").replace(charSequence3, String.valueOf(daysRemaining)));
                                }
                                charSequence3 = "[numDays]";
                            } else {
                                i6 = useCount;
                                i6 = useCount;
                                charSequence3 = "[numDays]";
                                z3 = false;
                            }
                        }
                        if (zAddIndividualGateUsage) {
                            i6 = useCount;
                            charSequence4 = charSequence3;
                            zAddIndividualGateUsage = addIndividualGateUsage(context, zAddIndividualGateUsage, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining, list3, "WATER PARK");
                            if (zAddIndividualGateUsage) {
                            }
                            str12 = "";
                            str13 = str12;
                            charSequence3 = charSequence4;
                        } else {
                            i6 = useCount;
                            z11 = zAddIndividualGateUsage;
                            if (i7 != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                                if (i7 == EntitlementViewPager.NO_DAYS_REMAINING) {
                                    if (i6 != EntitlementViewPager.NO_USAGE) {
                                        strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpNoDaysRemainingLabel");
                                        strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaNoVisitsRemainingLabel");
                                    }
                                } else if (i7 == EntitlementViewPager.SINGLE_DAY) {
                                    strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDayRemainingLabel");
                                    strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitRemainingLabel");
                                } else {
                                    strReplace = this.couchbaseResourceManager.getEntitlementCarouselString("wpDaysRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                    strReplace2 = this.couchbaseResourceManager.getEntitlementCarouselString("wpsOgaVisitsRemainingLabel").replace(charSequence3, String.valueOf(i7));
                                }
                                zAddIndividualGateUsage = z11;
                                str12 = strReplace;
                                str13 = strReplace2;
                                z4 = true;
                            }
                            zAddIndividualGateUsage = z11;
                            str12 = "";
                            str13 = str12;
                            z4 = false;
                        }
                        if (zAddIndividualGateUsage2) {
                            zAddIndividualGateUsage2 = addIndividualGateUsage(context, zAddIndividualGateUsage2, i6, ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining, list4, "OGA");
                            if (zAddIndividualGateUsage2) {
                            }
                            z8 = z5;
                        } else if (ogaDaysRemaining != EntitlementViewPager.INVALID_DAYS_REMAINING) {
                            if (ogaDaysRemaining == EntitlementViewPager.NO_DAYS_REMAINING) {
                                if (i6 == EntitlementViewPager.NO_USAGE) {
                                    z8 = false;
                                } else {
                                    ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaNoVisitsRemainingLabel"));
                                }
                            } else if (ogaDaysRemaining == EntitlementViewPager.SINGLE_DAY) {
                                ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitRemainingLabel"));
                            } else {
                                ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.setText(this.couchbaseResourceManager.getEntitlementCarouselString("ogaVisitsRemainingLabel").replace(charSequence3, String.valueOf(ogaDaysRemaining)));
                            }
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("themeParksLabel"));
                        ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(0);
                        TextView textView1117 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining;
                        textView1117.setTextColor(textView1117.getContext().getColor(R.color.text_dark_blue));
                        if (z4) {
                            if (z3) {
                                ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                            } else {
                                ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setText(this.couchbaseResourceManager.getEntitlementCarouselString("wpLabel"));
                                ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.setText(str12);
                            }
                        }
                        ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.setVisibility(0);
                        TextView textView1118 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining;
                        textView1118.setTextColor(textView1118.getContext().getColor(R.color.text_dark_blue));
                        if (z8) {
                            ogaUsageSkuLabel = this.couchbaseResourceManager.getOgaUsageSkuLabel(entitlement.getSku());
                            ogaUsageProductInstanceLabel = this.couchbaseResourceManager.getOgaUsageProductInstanceLabel(entitlement.getProductInstanceId());
                            ogaUsageOgaLabel = this.couchbaseResourceManager.getOgaUsageOgaLabel();
                            if (ogaUsageSkuLabel.isEmpty()) {
                                if (ogaUsageProductInstanceLabel.isEmpty()) {
                                    ogaUsageSkuLabel = ogaUsageProductInstanceLabel;
                                } else {
                                    ogaUsageSkuLabel = ogaUsageOgaLabel;
                                }
                            }
                            ticketsAndPassesEntitlementViewHolder2.ogaLabel.setText(ogaUsageSkuLabel);
                        }
                        ticketsAndPassesEntitlementViewHolder2.ogaLabel.setVisibility(0);
                        TextView textView1119 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining;
                        textView1119.setTextColor(textView1119.getContext().getColor(R.color.text_dark_blue));
                        str8 = entitlementCarouselString4;
                        z9 = z3;
                    } else {
                        ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                        context = context3;
                        charSequence2 = charSequence;
                        str6 = str5;
                        str7 = string;
                        z8 = z5;
                        str8 = entitlementCarouselString;
                        z9 = z3;
                    }
                    if (isCertificate(entitlement)) {
                        ticketsAndPassesEntitlementViewHolder2.themeParksLabel.setVisibility(8);
                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setText(f0.n(str6.replace(charSequence2, "<br>")));
                        ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.setTextColor(Color.parseColor(entitlementCarouselString8));
                        z8 = false;
                        z4 = false;
                        z7 = false;
                        zAddIndividualGateUsage = false;
                        zAddIndividualGateUsage2 = false;
                    }
                    entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("parkHoursLabel");
                    String parkHoursValue8 = getParkHoursValue(entitlement);
                    if (y.b(entitlementCarouselString2)) {
                        i4 = 0;
                        i5 = 8;
                        ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                    } else {
                        i4 = 0;
                        i5 = 8;
                        ticketsAndPassesEntitlementViewHolder2.layoutParkHours.setVisibility(8);
                    }
                    str9 = str8;
                    str10 = str7;
                    z10 = z7;
                }
                if (z10) {
                    ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesThemeParkValidDaysRemaining.setVisibility(i4);
                    ticketsAndPassesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(i5);
                } else {
                    ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesThemeParkValidDaysRemaining.setVisibility(i5);
                    ticketsAndPassesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(((isInHideTicketUsage(entitlement) && z9) || isCertificate(entitlement)) ? 0 : 8);
                }
                if (zAddIndividualGateUsage) {
                    ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining.setVisibility(0);
                    ticketsAndPassesEntitlementViewHolder2.layoutWpsOgaValidVisitsRemaining.setVisibility(8);
                } else {
                    ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining.setVisibility(8);
                    LinearLayout linearLayout18 = ticketsAndPassesEntitlementViewHolder2.layoutWpsOgaValidVisitsRemaining;
                    if (isInHideTicketUsage(entitlement)) {
                        i8 = 8;
                    } else {
                        i8 = 8;
                    }
                    linearLayout18.setVisibility(i8);
                }
                if (zAddIndividualGateUsage2) {
                    ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining.setVisibility(0);
                    ticketsAndPassesEntitlementViewHolder2.layoutOgaValidVisitsRemaining.setVisibility(8);
                } else {
                    ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining.setVisibility(8);
                    LinearLayout linearLayout19 = ticketsAndPassesEntitlementViewHolder2.layoutOgaValidVisitsRemaining;
                    if (isInHideTicketUsage(entitlement)) {
                        i9 = 8;
                    } else {
                        i9 = 8;
                    }
                    linearLayout19.setVisibility(i9);
                }
                LinearLayout linearLayout110 = ticketsAndPassesEntitlementViewHolder2.layoutValidTicketDates;
                if (z19) {
                    i10 = 8;
                } else {
                    i10 = 8;
                }
                linearLayout110.setVisibility(i10);
                TextView textView22 = ticketsAndPassesEntitlementViewHolder2.barcodeValidDate;
                if (y.b(str10)) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
                textView22.setVisibility(i11);
                TextView textView23 = ticketsAndPassesEntitlementViewHolder2.seeImportantDetails;
                if (CollectionUtils.isEmpty(ticketEntitlement.getTicketPolicyItems())) {
                    i12 = 8;
                } else {
                    i12 = 8;
                }
                textView23.setVisibility(i12);
                entitlementId = ticketEntitlement.getEntitlementId();
                str3 = str10;
                str4 = str9;
            } else {
                ticketsAndPassesEntitlementViewHolder2 = ticketsAndPassesEntitlementViewHolder;
                entitlement = entitlement;
                context = context3;
                entitlementId = "";
                str3 = entitlementId;
                str4 = str3;
            }
            ticketsAndPassesEntitlementViewHolder2.layoutBarcodeImage.setVisibility(z ? 0 : 8);
            if (z) {
                if (y.b(entitlementId) || entitlementId.trim().length() == 0) {
                    context2 = context;
                    entitlementCarouselString6 = this.couchbaseResourceManager.getEntitlementCarouselString("resortPackageEntitlementLabel");
                    ticketsAndPassesEntitlementViewHolder2.barcodeNum.setVisibility(8);
                    FrameLayout frameLayout = ticketsAndPassesEntitlementViewHolder2.frameLayoutBarcodeImage;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                    ticketsAndPassesEntitlementViewHolder2.resortPackageText.setVisibility(0);
                    ticketsAndPassesEntitlementViewHolder2.resortPackageText.setText(entitlementCarouselString6);
                    ticketsAndPassesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(8);
                } else {
                    ticketsAndPassesEntitlementViewHolder2.barcodeNum.setVisibility(0);
                    ticketsAndPassesEntitlementViewHolder2.resortPackageText.setVisibility(8);
                    context2 = context;
                    String str20 = entitlementId;
                    setBarcodeImage(str20, ticketsAndPassesEntitlementViewHolder2.barcodeImage, ticketsAndPassesEntitlementViewHolder2.frameLayoutBarcodeImage, "BLOCKED".equals(entitlement.getStatus()), isInHideBarcodeList(entitlement));
                    ticketsAndPassesEntitlementViewHolder2.barcodeNum.setText(str20);
                    TextView textView24 = ticketsAndPassesEntitlementViewHolder2.barcodeNum;
                    textView24.setContentDescription(context2.getString(R.string.tickets_and_passes_barcode_number_accessibility, TicketsAndPassesAccessibilityUtil.getTextWithIndividualDigits(textView24.getText().toString())));
                    if (this.isBarcodeBelowPoliciesRelocationEnabled) {
                        ticketsAndPassesEntitlementViewHolder2.barcodeImage.setImageDrawable(null);
                        FrameLayout frameLayout2 = ticketsAndPassesEntitlementViewHolder2.frameLayoutBarcodeImage;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(8);
                        }
                    }
                }
                ticketsAndPassesEntitlementViewHolder2.barcodeValidityText.setText(str4);
                ticketsAndPassesEntitlementViewHolder2.barcodeValidDate.setText(str3);
                ticketsAndPassesEntitlementViewHolder2.seeImportantDetails.setText(entitlementCarouselString9);
                seeImportantDetailsCustomAccessibility(ticketsAndPassesEntitlementViewHolder2.seeImportantDetails, i);
                assignHeaderColor(ticketsAndPassesEntitlementViewHolder2.layoutPassHeader, ticketsAndPassesEntitlementViewHolder2.ownerName, ticketsAndPassesEntitlementViewHolder2.cardName, ticketsAndPassesEntitlementViewHolder2.addOnsName, ticketsAndPassesEntitlementViewHolder2.ageGroup, ticketsAndPassesEntitlementViewHolder2.topBrickImage, ticketsAndPassesEntitlementViewHolder2.bottomBrickImage, entitlement, i);
                entitlement2 = entitlement;
                view.setTag(ticketsAndPassesEntitlementViewHolder2);
                CouchbaseResourceManager couchbaseResourceManager2 = this.couchbaseResourceManager;
                int size = this.entitlements.size();
                String string7 = ticketsAndPassesEntitlementViewHolder2.ownerName.getText().toString();
                String entitlementName2 = entitlement2.getEntitlementName();
                if (ticketsAndPassesEntitlementViewHolder2.resortPackageText.getVisibility() == 0) {
                    str14 = entitlementCarouselString6;
                } else {
                    str14 = "";
                }
                String string8 = ticketsAndPassesEntitlementViewHolder2.barcodeNum.getText().toString();
                if (ticketsAndPassesEntitlementViewHolder2.layoutValidDaysRemaining.getVisibility() == 0) {
                    string3 = "";
                } else if (ticketsAndPassesEntitlementViewHolder2.themeParksLabel.getVisibility() == 0) {
                    string3 = ticketsAndPassesEntitlementViewHolder2.themeParksLabel.getText().toString() + StringUtilsKt.DELIMITER + ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.getText().toString();
                } else {
                    string3 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.getText().toString();
                }
                if (ticketsAndPassesEntitlementViewHolder2.layoutWpsOgaValidVisitsRemaining.getVisibility() == 0) {
                    string4 = "";
                } else if (ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.getVisibility() == 0) {
                    string4 = ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.getText().toString() + StringUtilsKt.DELIMITER + ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.getText().toString();
                } else {
                    string4 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.getText().toString();
                }
                if (ticketsAndPassesEntitlementViewHolder2.layoutOgaValidVisitsRemaining.getVisibility() == 0) {
                    string5 = "";
                } else if (ticketsAndPassesEntitlementViewHolder2.ogaLabel.getVisibility() == 0) {
                    string5 = ticketsAndPassesEntitlementViewHolder2.ogaLabel.getText().toString() + StringUtilsKt.DELIMITER + ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.getText().toString();
                } else {
                    string5 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.getText().toString();
                }
                LinearLayout linearLayout20 = ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesThemeParkValidDaysRemaining;
                LinearLayout linearLayout21 = ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining;
                String str21 = string5;
                LinearLayout linearLayout22 = ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining;
                if (ticketsAndPassesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() != 0) {
                    str4 = "";
                }
                if (ticketsAndPassesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() != 0) {
                    str3 = "";
                }
                if (!isInHideBarcodeList(entitlement2) || this.isBarcodeBelowPoliciesRelocationEnabled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (ticketsAndPassesEntitlementViewHolder2.layoutParkHours.getVisibility() == 0) {
                    string6 = ticketsAndPassesEntitlementViewHolder2.parkHoursLabel.getText().toString();
                } else {
                    string6 = "";
                }
                ticketsAndPassesEntitlementViewHolder3 = ticketsAndPassesEntitlementViewHolder2;
                String entitlementBrickContentDescription = TicketsAndPassesAccessibilityUtil.getEntitlementBrickContentDescription(context2, couchbaseResourceManager2, size, i, string7, entitlementName2, str2, str, str14, string8, string3, string4, str21, linearLayout20, linearLayout21, linearLayout22, str4, str3, "", z12, string6, ticketsAndPassesEntitlementViewHolder2.layoutParkHours.getVisibility() == 0 ? ticketsAndPassesEntitlementViewHolder2.parkHoursValue.getText().toString() : "");
                view.setContentDescription(entitlementBrickContentDescription);
                saveContentDescription(i, entitlementBrickContentDescription);
                if ("BLOCKED".equals(entitlement.getStatus()) || TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, this.time) || entitlement.isGrayOutBarcode()) {
                    ticketsAndPassesEntitlementViewHolder3.themeParksDaysRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
                    ticketsAndPassesEntitlementViewHolder3.wpsOgaVisitsRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
                    ticketsAndPassesEntitlementViewHolder3.ogaVisitsRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
                }
                return view;
            }
            context2 = context;
            entitlementCarouselString6 = "";
            ticketsAndPassesEntitlementViewHolder2.barcodeValidityText.setText(str4);
            ticketsAndPassesEntitlementViewHolder2.barcodeValidDate.setText(str3);
            ticketsAndPassesEntitlementViewHolder2.seeImportantDetails.setText(entitlementCarouselString9);
            seeImportantDetailsCustomAccessibility(ticketsAndPassesEntitlementViewHolder2.seeImportantDetails, i);
            assignHeaderColor(ticketsAndPassesEntitlementViewHolder2.layoutPassHeader, ticketsAndPassesEntitlementViewHolder2.ownerName, ticketsAndPassesEntitlementViewHolder2.cardName, ticketsAndPassesEntitlementViewHolder2.addOnsName, ticketsAndPassesEntitlementViewHolder2.ageGroup, ticketsAndPassesEntitlementViewHolder2.topBrickImage, ticketsAndPassesEntitlementViewHolder2.bottomBrickImage, entitlement, i);
            entitlement2 = entitlement;
            view.setTag(ticketsAndPassesEntitlementViewHolder2);
            CouchbaseResourceManager couchbaseResourceManager3 = this.couchbaseResourceManager;
            int size2 = this.entitlements.size();
            String string9 = ticketsAndPassesEntitlementViewHolder2.ownerName.getText().toString();
            String entitlementName3 = entitlement2.getEntitlementName();
            if (ticketsAndPassesEntitlementViewHolder2.resortPackageText.getVisibility() == 0) {
                str14 = entitlementCarouselString6;
            } else {
                str14 = "";
            }
            String string10 = ticketsAndPassesEntitlementViewHolder2.barcodeNum.getText().toString();
            if (ticketsAndPassesEntitlementViewHolder2.layoutValidDaysRemaining.getVisibility() == 0) {
                string3 = "";
            } else if (ticketsAndPassesEntitlementViewHolder2.themeParksLabel.getVisibility() == 0) {
                string3 = ticketsAndPassesEntitlementViewHolder2.themeParksLabel.getText().toString() + StringUtilsKt.DELIMITER + ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.getText().toString();
            } else {
                string3 = ticketsAndPassesEntitlementViewHolder2.themeParksDaysRemaining.getText().toString();
            }
            if (ticketsAndPassesEntitlementViewHolder2.layoutWpsOgaValidVisitsRemaining.getVisibility() == 0) {
                string4 = "";
            } else if (ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.getVisibility() == 0) {
                string4 = ticketsAndPassesEntitlementViewHolder2.wpsOgaLabel.getText().toString() + StringUtilsKt.DELIMITER + ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.getText().toString();
            } else {
                string4 = ticketsAndPassesEntitlementViewHolder2.wpsOgaVisitsRemaining.getText().toString();
            }
            if (ticketsAndPassesEntitlementViewHolder2.layoutOgaValidVisitsRemaining.getVisibility() == 0) {
                string5 = "";
            } else if (ticketsAndPassesEntitlementViewHolder2.ogaLabel.getVisibility() == 0) {
                string5 = ticketsAndPassesEntitlementViewHolder2.ogaLabel.getText().toString() + StringUtilsKt.DELIMITER + ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.getText().toString();
            } else {
                string5 = ticketsAndPassesEntitlementViewHolder2.ogaVisitsRemaining.getText().toString();
            }
            LinearLayout linearLayout23 = ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesThemeParkValidDaysRemaining;
            LinearLayout linearLayout24 = ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesWaterParkValidDaysRemaining;
            String str22 = string5;
            LinearLayout linearLayout25 = ticketsAndPassesEntitlementViewHolder2.layoutIndividualGatesOgaValidDaysRemaining;
            if (ticketsAndPassesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() != 0) {
                str4 = "";
            }
            if (ticketsAndPassesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() != 0) {
                str3 = "";
            }
            if (isInHideBarcodeList(entitlement2)) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (ticketsAndPassesEntitlementViewHolder2.layoutParkHours.getVisibility() == 0) {
                string6 = ticketsAndPassesEntitlementViewHolder2.parkHoursLabel.getText().toString();
            } else {
                string6 = "";
            }
            ticketsAndPassesEntitlementViewHolder3 = ticketsAndPassesEntitlementViewHolder2;
            String entitlementBrickContentDescription2 = TicketsAndPassesAccessibilityUtil.getEntitlementBrickContentDescription(context2, couchbaseResourceManager3, size2, i, string9, entitlementName3, str2, str, str14, string10, string3, string4, str22, linearLayout23, linearLayout24, linearLayout25, str4, str3, "", z12, string6, ticketsAndPassesEntitlementViewHolder2.layoutParkHours.getVisibility() == 0 ? ticketsAndPassesEntitlementViewHolder2.parkHoursValue.getText().toString() : "");
            view.setContentDescription(entitlementBrickContentDescription2);
            saveContentDescription(i, entitlementBrickContentDescription2);
            if ("BLOCKED".equals(entitlement.getStatus())) {
                ticketsAndPassesEntitlementViewHolder3.themeParksDaysRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
                ticketsAndPassesEntitlementViewHolder3.wpsOgaVisitsRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
                ticketsAndPassesEntitlementViewHolder3.ogaVisitsRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
            } else {
                ticketsAndPassesEntitlementViewHolder3.themeParksDaysRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
                ticketsAndPassesEntitlementViewHolder3.wpsOgaVisitsRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
                ticketsAndPassesEntitlementViewHolder3.ogaVisitsRemaining.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.text_dark_blue));
            }
            return view;
        }

        private String getParkHoursValue(final Entitlement entitlement) {
            if (!(entitlement instanceof TicketEntitlement)) {
                return null;
            }
            TicketEntitlement ticketEntitlement = (TicketEntitlement) entitlement;
            if (y.b(ticketEntitlement.getParkId())) {
                return null;
            }
            ArrayList arrayListJ = q1.j(this.parkHoursScheduleRepository.findParkHours(TicketsAndPassesDateUtils.getDate(this.time, ticketEntitlement.getValidStartDate())));
            arrayListJ.removeIf(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return EntitlementViewPager.EntitlementViewPagerAdapter.e(entitlement, (Schedule) obj);
                }
            });
            arrayListJ.sort(Comparator.comparingLong(new com.disney.wdpro.facilityui.business.b()));
            long startDate = !arrayListJ.isEmpty() ? ((Schedule) arrayListJ.get(0)).getStartDate() : 0L;
            long endDate = !arrayListJ.isEmpty() ? ((Schedule) arrayListJ.get(0)).getEndDate() : 0L;
            if (startDate == 0 && endDate == 0) {
                return null;
            }
            return String.format("%1$s - %2$s", this.time.h(new Date(startDate), "h:mm a"), this.time.h(new Date(endDate), "h:mm a"));
        }

        /* JADX WARN: Code duplicated, block: B:196:0x06f9  */
        /* JADX WARN: Code duplicated, block: B:197:0x06fe  */
        /* JADX WARN: Code duplicated, block: B:201:0x070b  */
        /* JADX WARN: Code duplicated, block: B:204:0x0715  */
        /* JADX WARN: Code duplicated, block: B:211:0x072d  */
        private View getPassesView(ViewGroup viewGroup, Entitlement entitlement, int i, int i2, boolean z, boolean z2) {
            PassesEntitlementViewHolder passesEntitlementViewHolder;
            String entitlementName;
            String strTrim;
            String str;
            String str2;
            String str3;
            String str4;
            int i3;
            String entitlementId;
            String str5;
            String str6;
            String str7;
            int i4;
            int i5;
            String str8;
            String entitlementCarouselString;
            String str9;
            String string;
            String str10;
            String str11;
            boolean z3;
            String str12;
            String str13;
            int i6;
            String entitlementName2;
            String str14;
            String mepPassTypeName;
            CouchbaseResourceManager couchbaseResourceManager;
            String str15;
            View recycledView = getRecycledView();
            Object tag = recycledView == null ? null : recycledView.getTag();
            Context context = viewGroup.getContext();
            if (tag instanceof PassesEntitlementViewHolder) {
                passesEntitlementViewHolder = (PassesEntitlementViewHolder) tag;
                passesEntitlementViewHolder.clean();
            } else {
                recycledView = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
                passesEntitlementViewHolder = new PassesEntitlementViewHolder();
                passesEntitlementViewHolder.layoutPassHeader = recycledView.findViewById(R.id.layout_pass_header);
                passesEntitlementViewHolder.layoutValidDaysRemaining = (LinearLayout) recycledView.findViewById(R.id.valid_days_remaining_layout_group);
                passesEntitlementViewHolder.layoutValidTicketDates = (LinearLayout) recycledView.findViewById(R.id.valid_dates_layout_group);
                passesEntitlementViewHolder.layoutBarcodeImage = (LinearLayout) recycledView.findViewById(R.id.barcode_image_layout_group);
                passesEntitlementViewHolder.frameLayoutBarcodeImage = (FrameLayout) recycledView.findViewById(R.id.barcode_image_framelayout);
                passesEntitlementViewHolder.layoutParkEntryMessage = (LinearLayout) recycledView.findViewById(R.id.park_entry_layout_group);
                passesEntitlementViewHolder.layoutPaperTicketRequiredMessage = (LinearLayout) recycledView.findViewById(R.id.paper_ticket_required_layout_group);
                passesEntitlementViewHolder.cardName = (TextView) recycledView.findViewById(R.id.card_name);
                passesEntitlementViewHolder.addOnsName = (TextView) recycledView.findViewById(R.id.add_ons_name);
                passesEntitlementViewHolder.ageGroup = (TextView) recycledView.findViewById(R.id.age_group);
                passesEntitlementViewHolder.ownerName = (TextView) recycledView.findViewById(R.id.owner_name);
                passesEntitlementViewHolder.daysRemaining = (TextView) recycledView.findViewById(R.id.theme_parks_label);
                passesEntitlementViewHolder.remainingLabel = (TextView) recycledView.findViewById(R.id.theme_parks_days_remaining);
                passesEntitlementViewHolder.barcodeValidityText = (TextView) recycledView.findViewById(R.id.validity_label);
                passesEntitlementViewHolder.barcodeValidDate = (TextView) recycledView.findViewById(R.id.valid_dates);
                passesEntitlementViewHolder.barcodeImage = (ImageView) recycledView.findViewById(R.id.barcode_image);
                passesEntitlementViewHolder.barcodeNum = (TextView) recycledView.findViewById(R.id.barcode_number);
                passesEntitlementViewHolder.resortPackageText = (TextView) recycledView.findViewById(R.id.resort_package_tv);
                passesEntitlementViewHolder.entitlementBrick = recycledView.findViewById(R.id.entitlement_brick);
                passesEntitlementViewHolder.topBrickImage = (ImageView) recycledView.findViewById(R.id.img_top_brick);
                passesEntitlementViewHolder.bottomBrickImage = (ImageView) recycledView.findViewById(R.id.img_bottom_brick);
                passesEntitlementViewHolder.parkEntryTitle = (TextView) recycledView.findViewById(R.id.park_entry_title);
                passesEntitlementViewHolder.parkEntryDescription = (TextView) recycledView.findViewById(R.id.park_entry_description);
                passesEntitlementViewHolder.paperTicketRequiredTitle = (TextView) recycledView.findViewById(R.id.paper_ticket_required_title);
                passesEntitlementViewHolder.paperTicketRequiredDescription = (TextView) recycledView.findViewById(R.id.paper_ticket_required_description);
                passesEntitlementViewHolder.useCount = (TextView) recycledView.findViewById(R.id.use_count);
                if (!this.isFastPassEnabled) {
                    passesEntitlementViewHolder.avatarImage = (ImageView) recycledView.findViewById(R.id.avatar);
                }
                passesEntitlementViewHolder.layoutBarcodeImage.setVisibility(z ? 0 : 8);
            }
            View view = recycledView;
            PassesEntitlementViewHolder passesEntitlementViewHolder2 = passesEntitlementViewHolder;
            String guestFullName = entitlement instanceof GuestName ? ((GuestName) entitlement).getGuestFullName() : "";
            if (entitlement instanceof AgeGroup) {
                String ageGroup = ((AgeGroup) entitlement).getAgeGroup();
                if (CollectionUtils.isEmpty(entitlement.getEntitlementAddOns())) {
                    if (entitlement instanceof MainEntrancePassEntitlement) {
                        MainEntrancePassEntitlement mainEntrancePassEntitlement = (MainEntrancePassEntitlement) entitlement;
                        boolean zIsReplacement = mainEntrancePassEntitlement.getMepDetails() != null ? mainEntrancePassEntitlement.getMepDetails().isReplacement() : false;
                        String entitlementCarouselString2 = this.couchbaseResourceManager.getEntitlementCarouselString("mepReplacementLabel");
                        if (!zIsReplacement || y.b(entitlementCarouselString2)) {
                            entitlementName2 = entitlement.getEntitlementName();
                        } else {
                            entitlementName2 = entitlement.getEntitlementName() + StringUtilsKt.DELIMITER + entitlementCarouselString2;
                        }
                        String str16 = entitlementName2;
                        try {
                            if (((MainEntrancePassEntitlement) entitlement).getMepDetails() != null) {
                                String discount = ((MainEntrancePassEntitlement) entitlement).getMepDetails().getDiscount();
                                if (y.b(discount)) {
                                    str14 = "";
                                } else {
                                    str14 = " Discount " + discount;
                                }
                                try {
                                    mepPassTypeName = !y.b(((MainEntrancePassEntitlement) entitlement).getMepDetails().getPassType()) ? EntitlementData.MepPassType.valueOf(((MainEntrancePassEntitlement) entitlement).getMepDetails().getPassType()).getMepPassTypeName() : "";
                                } catch (Exception e) {
                                    e = e;
                                    e.getMessage();
                                }
                            } else {
                                mepPassTypeName = "";
                                str14 = mepPassTypeName;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str14 = "";
                        }
                        strTrim = (mepPassTypeName + str14).trim();
                        entitlementName = str16;
                    } else {
                        entitlementName = entitlement.getEntitlementName() + TicketsAndPassesStringUtils.VALID_NEW_LINE + ageGroup;
                        strTrim = "";
                    }
                    str = ageGroup;
                } else {
                    entitlementName = entitlement.getEntitlementName();
                    if (entitlement.getEntitlementAddOns().size() > 1) {
                        couchbaseResourceManager = this.couchbaseResourceManager;
                        str15 = "prefixAddOnMultiLabel";
                    } else {
                        couchbaseResourceManager = this.couchbaseResourceManager;
                        str15 = "prefixAddOnLabel";
                    }
                    strTrim = couchbaseResourceManager.getEntitlementCarouselString(str15) + String.join(TicketsAndPassesAccessibilityUtil.LABEL_SEPARATOR, entitlement.getEntitlementAddOns());
                }
                str = ageGroup;
            } else {
                context = context;
                entitlementName = "";
                strTrim = entitlementName;
                str = strTrim;
            }
            if (entitlement instanceof AnnualPassEntitlement) {
                AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) entitlement;
                boolean zB = y.b(annualPassEntitlement.getFormattedDate());
                String entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("expiresDateLabel");
                if (zB) {
                    str12 = entitlementCarouselString3;
                    str13 = "";
                } else {
                    String formattedDate = annualPassEntitlement.getFormattedDate();
                    String config = this.couchbaseResourceManager.getConfig("temporaryExpirationDate");
                    if (!y.b(config)) {
                        config = TicketsAndPassesDateUtils.getFormattedDate(this.time, config);
                    }
                    if (annualPassEntitlement.getUseCount() == 0 && !y.b(config) && TicketsAndPassesDateUtils.getDate(this.time, annualPassEntitlement.getFormattedDate()).after(TicketsAndPassesDateUtils.getDate(this.time, config))) {
                        entitlementCarouselString3 = this.couchbaseResourceManager.getEntitlementCarouselString("temporaryExpiresDateLabel");
                        str12 = entitlementCarouselString3;
                        str13 = "";
                    } else {
                        str12 = entitlementCarouselString3;
                        str13 = formattedDate;
                    }
                }
                passesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(8);
                passesEntitlementViewHolder2.layoutValidTicketDates.setVisibility(!zB ? 0 : 8);
                passesEntitlementViewHolder2.barcodeValidDate.setVisibility(y.b(str13) ? 8 : 0);
                passesEntitlementViewHolder2.layoutParkEntryMessage.setVisibility(8);
                passesEntitlementViewHolder2.layoutPaperTicketRequiredMessage.setVisibility(8);
                passesEntitlementViewHolder2.useCount.setVisibility(8);
                if (!this.couchbaseResourceManager.isUseCountEnabled() || (!annualPassEntitlement.isPrimaryGuest() && entitlement.isShared())) {
                    i6 = 1;
                    str7 = "";
                } else {
                    i6 = 1;
                    String entitlementCarouselString4 = annualPassEntitlement.getUseCount() == 1 ? this.couchbaseResourceManager.getEntitlementCarouselString("usedTimeLabel") : this.couchbaseResourceManager.getEntitlementCarouselString("usedTimesLabel").replace("[useCount]", String.valueOf(annualPassEntitlement.getUseCount()));
                    passesEntitlementViewHolder2.useCount.setVisibility(0);
                    passesEntitlementViewHolder2.useCount.setText(useCountSpannableString(entitlementCarouselString4));
                    str7 = entitlementCarouselString4;
                }
                if (this.isFastPassEnabled) {
                    ImageView imageView = passesEntitlementViewHolder2.avatarImage;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    String str17 = guestFullName;
                    View view2 = passesEntitlementViewHolder2.layoutPassHeader;
                    TextView textView = passesEntitlementViewHolder2.ownerName;
                    TextView textView2 = passesEntitlementViewHolder2.cardName;
                    TextView textView3 = passesEntitlementViewHolder2.addOnsName;
                    int i7 = i6;
                    TextView textView4 = passesEntitlementViewHolder2.ageGroup;
                    ImageView imageView2 = passesEntitlementViewHolder2.topBrickImage;
                    ImageView imageView3 = passesEntitlementViewHolder2.bottomBrickImage;
                    str4 = TicketsAndPassesStringUtils.VALID_NEW_LINE;
                    str3 = StringUtilsKt.DELIMITER;
                    str2 = str17;
                    i3 = i7;
                    assignHeaderColor(view2, textView, textView2, textView3, textView4, imageView2, imageView3, entitlement, i);
                } else {
                    str4 = TicketsAndPassesStringUtils.VALID_NEW_LINE;
                    str2 = guestFullName;
                    str3 = StringUtilsKt.DELIMITER;
                    i3 = i6;
                    ImageView imageView4 = passesEntitlementViewHolder2.avatarImage;
                    if (imageView4 != null) {
                        imageView4.setVisibility(0);
                    }
                    this.picasso.load(annualPassEntitlement.getAvatarImageUrl()).placeholder(R.drawable.mickeydefault).fit().error(R.drawable.mickeydefault).transform(new com.disney.wdpro.support.widget.b()).into(passesEntitlementViewHolder2.avatarImage);
                }
                entitlementId = annualPassEntitlement.getEntitlementId();
                str5 = str12;
                str6 = str13;
            } else {
                str2 = guestFullName;
                str3 = StringUtilsKt.DELIMITER;
                str4 = TicketsAndPassesStringUtils.VALID_NEW_LINE;
                strTrim = strTrim;
                view = view;
                i3 = 1;
                if (entitlement instanceof MainEntrancePassEntitlement) {
                    MainEntrancePassEntitlement mainEntrancePassEntitlement2 = (MainEntrancePassEntitlement) entitlement;
                    passesEntitlementViewHolder2.paperTicketRequiredTitle.setText(this.couchbaseResourceManager.getEntitlementCarouselString("mepPrintTicketMessage"));
                    passesEntitlementViewHolder2.paperTicketRequiredDescription.setText(this.couchbaseResourceManager.getEntitlementCarouselString("mepPrintTicketDescription"));
                    if (mainEntrancePassEntitlement2.getMepDetails() == null || !mainEntrancePassEntitlement2.getMepDetails().isHasPartnerPass()) {
                        i4 = 0;
                        i5 = 8;
                        passesEntitlementViewHolder2.layoutParkEntryMessage.setVisibility(8);
                    } else {
                        String entitlementCarouselString5 = this.couchbaseResourceManager.getEntitlementCarouselString("mepParkEntryMessage");
                        String entitlementCarouselString6 = this.couchbaseResourceManager.getEntitlementCarouselString("mepParkEntryDescription");
                        if (y.b(entitlementCarouselString5) && y.b(entitlementCarouselString6)) {
                            passesEntitlementViewHolder2.layoutParkEntryMessage.setVisibility(8);
                            i4 = 0;
                        } else {
                            if (y.b(entitlementCarouselString5)) {
                                passesEntitlementViewHolder2.parkEntryTitle.setVisibility(8);
                                i4 = 0;
                            } else {
                                passesEntitlementViewHolder2.parkEntryTitle.setText(entitlementCarouselString5);
                                i4 = 0;
                                passesEntitlementViewHolder2.parkEntryTitle.setVisibility(0);
                            }
                            if (y.b(entitlementCarouselString6)) {
                                passesEntitlementViewHolder2.parkEntryDescription.setVisibility(8);
                            } else {
                                passesEntitlementViewHolder2.parkEntryDescription.setText(entitlementCarouselString6);
                                passesEntitlementViewHolder2.parkEntryDescription.setVisibility(i4);
                            }
                            passesEntitlementViewHolder2.layoutParkEntryMessage.setVisibility(i4);
                        }
                        i5 = 8;
                    }
                    passesEntitlementViewHolder2.layoutPaperTicketRequiredMessage.setVisibility(i4);
                    passesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(i5);
                    passesEntitlementViewHolder2.layoutValidTicketDates.setVisibility(i5);
                    passesEntitlementViewHolder2.barcodeValidDate.setVisibility(i5);
                    passesEntitlementViewHolder2.useCount.setVisibility(i5);
                    if (this.isFastPassEnabled) {
                        ImageView imageView5 = passesEntitlementViewHolder2.avatarImage;
                        if (imageView5 != null) {
                            imageView5.setVisibility(i5);
                        }
                        assignHeaderColor(passesEntitlementViewHolder2.layoutPassHeader, passesEntitlementViewHolder2.ownerName, passesEntitlementViewHolder2.cardName, passesEntitlementViewHolder2.addOnsName, passesEntitlementViewHolder2.ageGroup, passesEntitlementViewHolder2.topBrickImage, passesEntitlementViewHolder2.bottomBrickImage, entitlement, i);
                    } else {
                        ImageView imageView6 = passesEntitlementViewHolder2.avatarImage;
                        if (imageView6 != null) {
                            imageView6.setVisibility(0);
                        }
                        this.picasso.load(mainEntrancePassEntitlement2.getAvatarImageUrl()).placeholder(R.drawable.mickeydefault).fit().error(R.drawable.mickeydefault).transform(new com.disney.wdpro.support.widget.b()).into(passesEntitlementViewHolder2.avatarImage);
                    }
                    entitlementId = mainEntrancePassEntitlement2.getEntitlementId();
                    str5 = "";
                } else {
                    entitlementId = "";
                    str5 = entitlementId;
                }
                str6 = str5;
                str7 = str6;
            }
            passesEntitlementViewHolder2.ownerName.setText(str2);
            passesEntitlementViewHolder2.cardName.setText(entitlementName);
            if (!y.b(strTrim) || (entitlement instanceof MainEntrancePassEntitlement)) {
                passesEntitlementViewHolder2.cardName.setMinLines(i3);
                passesEntitlementViewHolder2.cardName.setMaxLines(3);
                passesEntitlementViewHolder2.cardName.setEllipsize(TextUtils.TruncateAt.END);
                androidx.core.widget.i.f(passesEntitlementViewHolder2.cardName, 0);
                passesEntitlementViewHolder2.ageGroup.setVisibility(0);
                passesEntitlementViewHolder2.ageGroup.setText(str);
                passesEntitlementViewHolder2.addOnsName.setVisibility(y.b(strTrim) ? 8 : 0);
                str8 = strTrim;
                passesEntitlementViewHolder2.addOnsName.setText(str8);
            } else {
                passesEntitlementViewHolder2.cardName.setMinLines(3);
                passesEntitlementViewHolder2.addOnsName.setVisibility(8);
                passesEntitlementViewHolder2.ageGroup.setVisibility(8);
                str8 = strTrim;
            }
            if (y.b(entitlementId) || entitlementId.trim().length() == 0) {
                entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("resortPackageEntitlementLabel");
                passesEntitlementViewHolder2.barcodeNum.setVisibility(8);
                FrameLayout frameLayout = passesEntitlementViewHolder2.frameLayoutBarcodeImage;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                passesEntitlementViewHolder2.resortPackageText.setVisibility(0);
                passesEntitlementViewHolder2.resortPackageText.setText(entitlementCarouselString);
                passesEntitlementViewHolder2.layoutValidDaysRemaining.setVisibility(8);
            } else {
                passesEntitlementViewHolder2.barcodeNum.setVisibility(0);
                passesEntitlementViewHolder2.resortPackageText.setVisibility(8);
                setBarcodeImage(entitlementId, passesEntitlementViewHolder2.barcodeImage, passesEntitlementViewHolder2.frameLayoutBarcodeImage, "BLOCKED".equals(entitlement.getStatus()), isInHideBarcodeList(entitlement));
                passesEntitlementViewHolder2.barcodeNum.setText(entitlementId);
                entitlementCarouselString = "";
            }
            passesEntitlementViewHolder2.barcodeValidityText.setText(str5);
            passesEntitlementViewHolder2.barcodeValidDate.setText(str6);
            CouchbaseResourceManager couchbaseResourceManager2 = this.couchbaseResourceManager;
            int size = this.entitlements.size();
            String string2 = passesEntitlementViewHolder2.ownerName.getText().toString();
            String entitlementName3 = entitlement.getEntitlementName();
            String str18 = passesEntitlementViewHolder2.resortPackageText.getVisibility() == 0 ? entitlementCarouselString : "";
            String string3 = passesEntitlementViewHolder2.barcodeNum.getText().toString();
            if (passesEntitlementViewHolder2.layoutValidDaysRemaining.getVisibility() == 0) {
                if (passesEntitlementViewHolder2.daysRemaining.getVisibility() == 0) {
                    string = passesEntitlementViewHolder2.daysRemaining.getText().toString() + str3 + passesEntitlementViewHolder2.remainingLabel.getText().toString();
                } else {
                    string = passesEntitlementViewHolder2.remainingLabel.getText().toString();
                }
            } else {
                if (passesEntitlementViewHolder2.layoutParkEntryMessage.getVisibility() != 0) {
                    String str19 = str4;
                    if (passesEntitlementViewHolder2.layoutPaperTicketRequiredMessage.getVisibility() == 0) {
                        string = passesEntitlementViewHolder2.paperTicketRequiredTitle.getText().toString() + str19 + passesEntitlementViewHolder2.paperTicketRequiredDescription.getText().toString();
                    } else {
                        str9 = "";
                    }
                    if (passesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() == 0) {
                        str11 = str6;
                    } else {
                        str11 = "";
                    }
                    if (passesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() != 0) {
                        str6 = "";
                    }
                    String string4 = passesEntitlementViewHolder2.useCount.getVisibility() == 0 ? useCountSpannableString(str7).toString() : "";
                    if (!isInHideBarcodeList(entitlement) || this.isBarcodeBelowPoliciesRelocationEnabled) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    View view3 = view;
                    String entitlementBrickContentDescription = TicketsAndPassesAccessibilityUtil.getEntitlementBrickContentDescription(context, couchbaseResourceManager2, size, i, string2, entitlementName3, str8, str, str18, string3, str9, "", "", null, null, null, str11, str6, string4, z3, "", "");
                    view3.setContentDescription(entitlementBrickContentDescription);
                    saveContentDescription(i, entitlementBrickContentDescription);
                    view3.setTag(passesEntitlementViewHolder2);
                    return view3;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(passesEntitlementViewHolder2.parkEntryTitle.getText().toString());
                String str20 = str4;
                sb.append(str20);
                sb.append(passesEntitlementViewHolder2.parkEntryDescription.getText().toString());
                if (passesEntitlementViewHolder2.layoutPaperTicketRequiredMessage.getVisibility() == 0) {
                    str10 = str20 + passesEntitlementViewHolder2.paperTicketRequiredTitle.getText().toString() + str20 + passesEntitlementViewHolder2.paperTicketRequiredDescription.getText().toString();
                } else {
                    str10 = "";
                }
                sb.append(str10);
                string = sb.toString();
            }
            str9 = string;
            if (passesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() == 0) {
                str11 = str6;
            } else {
                str11 = "";
            }
            if (passesEntitlementViewHolder2.layoutValidTicketDates.getVisibility() != 0) {
                str6 = "";
            }
            String string5 = passesEntitlementViewHolder2.useCount.getVisibility() == 0 ? useCountSpannableString(str7).toString() : "";
            if (isInHideBarcodeList(entitlement)) {
                z3 = true;
            } else {
                z3 = true;
            }
            View view4 = view;
            String entitlementBrickContentDescription2 = TicketsAndPassesAccessibilityUtil.getEntitlementBrickContentDescription(context, couchbaseResourceManager2, size, i, string2, entitlementName3, str8, str, str18, string3, str9, "", "", null, null, null, str11, str6, string5, z3, "", "");
            view4.setContentDescription(entitlementBrickContentDescription2);
            saveContentDescription(i, entitlementBrickContentDescription2);
            view4.setTag(passesEntitlementViewHolder2);
            return view4;
        }

        private View getRecycledView() {
            if (this.recycledViewsStack.isEmpty()) {
                return null;
            }
            return this.recycledViewsStack.pop();
        }

        private View getTheatreTicketView(ViewGroup viewGroup, Entitlement entitlement, int i) {
            TheatreTicketViewHolder theatreTicketViewHolder;
            View recycledView = getRecycledView();
            Object tag = recycledView == null ? null : recycledView.getTag();
            if (tag instanceof TheatreTicketViewHolder) {
                theatreTicketViewHolder = (TheatreTicketViewHolder) tag;
                theatreTicketViewHolder.clean();
            } else {
                recycledView = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.single_item_card_box_adapter_theatre_view, viewGroup, false);
                theatreTicketViewHolder = new TheatreTicketViewHolder();
                theatreTicketViewHolder.layoutTicketHeader = (LinearLayout) recycledView.findViewById(R.id.layout_ticket_header);
                theatreTicketViewHolder.playTitle = (TextView) recycledView.findViewById(R.id.play_title);
                theatreTicketViewHolder.playDate = (TextView) recycledView.findViewById(R.id.play_date);
                theatreTicketViewHolder.sectionName = (TextView) recycledView.findViewById(R.id.section_name);
                theatreTicketViewHolder.barcodeImage = (ImageView) recycledView.findViewById(R.id.barcode_image);
                theatreTicketViewHolder.barcodeNum = (TextView) recycledView.findViewById(R.id.barcode_number);
            }
            TheatreTicketEntitlement theatreTicketEntitlement = (TheatreTicketEntitlement) entitlement;
            String entitlementName = theatreTicketEntitlement.getEntitlementName();
            String formattedDate = theatreTicketEntitlement.getFormattedDate();
            theatreTicketViewHolder.playTitle.setText(entitlementName);
            theatreTicketViewHolder.playDate.setText(formattedDate);
            theatreTicketViewHolder.sectionName.setText(String.format(viewGroup.getContext().getString(R.string.shdr_theatre_ticket_section_info), theatreTicketEntitlement.getSectionName(), theatreTicketEntitlement.getRowName(), theatreTicketEntitlement.getSeatName()));
            theatreTicketViewHolder.barcodeNum.setText(theatreTicketEntitlement.getEntitlementId());
            setBarcodeImage(theatreTicketEntitlement.getEntitlementId(), theatreTicketViewHolder.barcodeImage, null, "BLOCKED".equals(entitlement.getStatus()), isInHideBarcodeList(entitlement));
            assignHeaderColor(theatreTicketViewHolder.layoutTicketHeader, null, null, null, null, null, null, theatreTicketEntitlement, i);
            recycledView.setTag(theatreTicketViewHolder);
            return recycledView;
        }

        private View getTicketOrderView(ViewGroup viewGroup, Entitlement entitlement, int i) {
            TicketOrderViewHolder ticketOrderViewHolder;
            View recycledView = getRecycledView();
            Object tag = recycledView == null ? null : recycledView.getTag();
            if (tag instanceof TicketOrderViewHolder) {
                ticketOrderViewHolder = (TicketOrderViewHolder) tag;
                ticketOrderViewHolder.clean();
            } else {
                recycledView = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.single_item_card_box_adapter_ticket_order_view, viewGroup, false);
                ticketOrderViewHolder = new TicketOrderViewHolder();
                ticketOrderViewHolder.layoutTicketHeader = (LinearLayout) recycledView.findViewById(R.id.layout_ticket_header);
                ticketOrderViewHolder.ownerName = (TextView) recycledView.findViewById(R.id.owner_name);
                ticketOrderViewHolder.ticketDate = (TextView) recycledView.findViewById(R.id.ticket_date);
                ticketOrderViewHolder.partyMix = (TextView) recycledView.findViewById(R.id.party_mix);
                ticketOrderViewHolder.confirmationNumber = (TextView) recycledView.findViewById(R.id.confirmation_number);
                ticketOrderViewHolder.reminderText = (TextView) recycledView.findViewById(R.id.ticket_order_reminder);
            }
            View view = recycledView;
            TicketOrderViewHolder ticketOrderViewHolder2 = ticketOrderViewHolder;
            TicketOrderEntitlement ticketOrderEntitlement = (TicketOrderEntitlement) entitlement;
            Context context = viewGroup.getContext();
            ticketOrderViewHolder2.ownerName.setText(String.format(context.getString(R.string.shdr_owner_name_string), ticketOrderEntitlement.getGuestFirstName(), ticketOrderEntitlement.getGuestLastName()));
            ticketOrderViewHolder2.ticketDate.setText(ticketOrderEntitlement.getFormattedDate());
            ticketOrderViewHolder2.partyMix.setText(makePartyMix(ticketOrderEntitlement, context));
            ticketOrderViewHolder2.confirmationNumber.setText(ticketOrderEntitlement.getConfirmationNumber());
            assignHeaderColor(ticketOrderViewHolder2.layoutTicketHeader, ticketOrderViewHolder2.ownerName, null, null, null, null, null, ticketOrderEntitlement, i);
            ticketOrderViewHolder2.reminderText.setTextColor(Color.parseColor(EntitlementViewPager.headerColorsArray[getColorIndex(i)]));
            view.setTag(ticketOrderViewHolder2);
            return view;
        }

        public static /* synthetic */ boolean h(ParkAccessDetails parkAccessDetails) {
            return parkAccessDetails.getDaysAllowed() > 0 && parkAccessDetails.getDaysRemaining() >= EntitlementViewPager.NO_DAYS_REMAINING && parkAccessDetails.getDaysRemaining() <= EntitlementViewPager.MAXIMUM_DAYS_REMAINING;
        }

        private boolean initBarcodeBelowPoliciesViewsIfNeeded() {
            if (!this.isBarcodeBelowPoliciesRelocationEnabled) {
                return false;
            }
            if (this.barcodeBelowPoliciesViewsInitialized) {
                return this.barcodeBelowPoliciesLayoutGroup != null;
            }
            View rootView = this.pager.getRootView();
            if (rootView == null) {
                return false;
            }
            this.barcodeBelowPoliciesLayoutGroup = (LinearLayout) rootView.findViewById(R.id.barcode_below_policies_layout_group);
            this.barcodeBelowPoliciesImageFrameLayout = (FrameLayout) rootView.findViewById(R.id.barcode_below_policies_image_framelayout);
            this.barcodeBelowPoliciesImage = (ImageView) rootView.findViewById(R.id.barcode_below_policies_image);
            this.barcodeBelowDescription = (TextView) rootView.findViewById(R.id.barcode_below_description);
            this.barcodeBelowPoliciesNumber = (TextView) rootView.findViewById(R.id.barcode_below_policies_number);
            this.barcodeBelowPoliciesResortPackageText = (TextView) rootView.findViewById(R.id.barcode_below_policies_resort_package_tv);
            this.ticketUsagePolicyLayout = (LinearLayout) rootView.findViewById(R.id.policy_layout);
            if (this.barcodeBelowPoliciesLayoutGroup == null || this.barcodeBelowPoliciesImageFrameLayout == null || this.barcodeBelowPoliciesImage == null || this.barcodeBelowPoliciesNumber == null || this.barcodeBelowPoliciesResortPackageText == null) {
                return false;
            }
            this.barcodeBelowPoliciesViewsInitialized = true;
            return true;
        }

        private boolean isCertificate(Entitlement entitlement) {
            if (this.isEntitlementDaysClassificationEnabled) {
                return entitlement.isCertificate();
            }
            return entitlement.getAlternateIdentifierSku().equals(entitlement.getSku()) && entitlement.isAddToDeviceHidden();
        }

        private boolean isInHideBarcodeList(Entitlement entitlement) {
            int daysRemaining;
            String formattedStartDate;
            boolean hideBarcodeListSkus = this.couchbaseResourceManager.getHideBarcodeListSkus(entitlement.getSku());
            boolean hideBarcodeListProductInstances = this.couchbaseResourceManager.getHideBarcodeListProductInstances(entitlement.getProductInstanceId());
            boolean hideBarcodeListProductTypes = this.couchbaseResourceManager.getHideBarcodeListProductTypes(entitlement.getProductTypeId());
            boolean hideBarcodeListCategories = this.couchbaseResourceManager.getHideBarcodeListCategories(entitlement.getCategory() != null ? entitlement.getCategory().getId() : "");
            boolean z = entitlement instanceof MainEntrancePassEntitlement;
            boolean zIsEntitlementExpired = false;
            boolean z2 = z && this.couchbaseResourceManager.getHideBarcodeListMainEntrancePass();
            boolean z3 = isCertificate(entitlement) && this.couchbaseResourceManager.getHideBarcodeListExchangeCertificate();
            boolean hideBarcodeListToggle = this.couchbaseResourceManager.getHideBarcodeListToggle("futureValidStartDate");
            boolean hideBarcodeListToggle2 = this.couchbaseResourceManager.getHideBarcodeListToggle("noDaysRemaining");
            boolean hideBarcodeListToggle3 = this.couchbaseResourceManager.getHideBarcodeListToggle("usedTicket");
            boolean hideBarcodeListToggle4 = this.couchbaseResourceManager.getHideBarcodeListToggle("expiredTicket");
            if (hideBarcodeListToggle) {
                if (entitlement instanceof TicketEntitlement) {
                    formattedStartDate = ((TicketEntitlement) entitlement).getValidStartDate();
                } else if (z) {
                    formattedStartDate = ((MainEntrancePassEntitlement) entitlement).getFormattedStartDate();
                } else {
                    formattedStartDate = entitlement instanceof AnnualPassEntitlement ? ((AnnualPassEntitlement) entitlement).getFormattedStartDate() : null;
                }
                hideBarcodeListToggle = TicketsAndPassesDateUtils.isFutureDate(formattedStartDate, this.time);
            }
            if (hideBarcodeListToggle2) {
                if (entitlement instanceof TicketEntitlement) {
                    daysRemaining = ((TicketEntitlement) entitlement).getDaysRemaining();
                } else if (z) {
                    daysRemaining = ((MainEntrancePassEntitlement) entitlement).getDaysRemaining();
                } else {
                    daysRemaining = entitlement instanceof AnnualPassEntitlement ? ((AnnualPassEntitlement) entitlement).getDaysRemaining() : 0;
                }
                hideBarcodeListToggle2 = daysRemaining == EntitlementViewPager.NO_DAYS_REMAINING;
            }
            if (hideBarcodeListToggle3) {
                hideBarcodeListToggle3 = entitlement.getUseCount() > 0;
            }
            if (!hideBarcodeListToggle4) {
                zIsEntitlementExpired = hideBarcodeListToggle4;
            } else if (!(entitlement instanceof AnnualPassEntitlement)) {
                zIsEntitlementExpired = TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, this.time);
            }
            if (z2 || hideBarcodeListToggle || hideBarcodeListToggle2 || hideBarcodeListToggle3 || zIsEntitlementExpired || z3 || hideBarcodeListSkus || hideBarcodeListProductInstances || hideBarcodeListProductTypes || entitlement.getStatus().equals("BLOCKED")) {
                return true;
            }
            return hideBarcodeListCategories;
        }

        private boolean isInHideTicketUsage(Entitlement entitlement) {
            boolean zIsTicketUsageHidden = entitlement.isTicketUsageHidden();
            boolean hideTicketUsageSkus = this.couchbaseResourceManager.getHideTicketUsageSkus(entitlement.getSku());
            boolean hideTicketUsageProductInstances = this.couchbaseResourceManager.getHideTicketUsageProductInstances(entitlement.getProductInstanceId());
            boolean hideTicketUsageProductTypes = this.couchbaseResourceManager.getHideTicketUsageProductTypes(entitlement.getProductTypeId());
            boolean hideTicketUsageCategories = this.couchbaseResourceManager.getHideTicketUsageCategories(entitlement.getCategory() != null ? entitlement.getCategory().getId() : "");
            boolean z = false;
            boolean z2 = (entitlement instanceof MainEntrancePassEntitlement) && this.couchbaseResourceManager.getHideTicketUsageMainEntrancePass();
            if (isCertificate(entitlement) && this.couchbaseResourceManager.getHideTicketUsageExchangeCertificate()) {
                z = true;
            }
            if (zIsTicketUsageHidden || z2 || z || hideTicketUsageSkus || hideTicketUsageProductInstances || hideTicketUsageProductTypes) {
                return true;
            }
            return hideTicketUsageCategories;
        }

        private boolean isPriorToValidStartDate(Entitlement entitlement) {
            if (entitlement instanceof FormattedStartDate) {
                return TicketsAndPassesDateUtils.isFutureDate(((FormattedStartDate) entitlement).getFormattedStartDate(), this.time);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$getGenericTicketsAndPassesView$0(View view) {
            this.onSeeImportantDetailsClickedListener.onClick();
        }

        private String makePartyMix(TicketOrderEntitlement ticketOrderEntitlement, Context context) {
            StringBuilder sb = new StringBuilder();
            sb.append(ticketOrderEntitlement.getEntitlementName() + " - ");
            boolean z = ticketOrderEntitlement.getChild() > 0 || ticketOrderEntitlement.getSenior() > 0;
            boolean z2 = ticketOrderEntitlement.getSenior() > 0;
            sb.append(processWord(context.getString(R.string.shdr_tickets_and_passes_ticket_order_adult), z, ticketOrderEntitlement.getAdult()));
            sb.append(processWord(context.getString(R.string.shdr_tickets_and_passes_ticket_order_child), z2, ticketOrderEntitlement.getChild()));
            sb.append(processWord(context.getString(R.string.shdr_tickets_and_passes_ticket_order_senior), false, ticketOrderEntitlement.getSenior()));
            return sb.toString();
        }

        private static String processWord(String str, boolean z, int i) {
            String str2 = z ? TicketsAndPassesAccessibilityUtil.LABEL_SEPARATOR : "";
            if (i == 0) {
                return "";
            }
            return Integer.toString(i) + StringUtilsKt.DELIMITER + str + str2;
        }

        private void saveContentDescription(int i, String str) {
            TicketsAndPassesAccessibilityUtil.saveContentDescription(i, str);
        }

        private void seeImportantDetailsCustomAccessibility(final TextView textView, final int i) {
            this.pager.addOnPageChangeListener(new ViewPager.j() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager.EntitlementViewPagerAdapter.1
                public void onPageScrollStateChanged(int i2) {
                }

                public void onPageScrolled(int i2, float f, int i3) {
                }

                public void onPageSelected(int i2) {
                    if (i != i2) {
                        textView.setImportantForAccessibility(2);
                    } else {
                        textView.setImportantForAccessibility(1);
                    }
                }
            });
            if (i == currentPosition) {
                textView.setImportantForAccessibility(1);
            }
        }

        private void setBarcodeImage(String str, ImageView imageView, FrameLayout frameLayout, boolean z, boolean z2) {
            if (y.b(str) || str.trim().isEmpty() || ((z && !this.isBlockedPassesBarcodeEnabled) || z2)) {
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                imageView.setImageResource(0);
            } else {
                this.picasso.load(BarcodeRequestHandler.toUri(str)).placeholder(R.drawable.barcode_default).fit().into(imageView);
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            }
        }

        private void setBrickColor(View view, int i) {
            view.setBackgroundColor(i);
        }

        private void setBrickImage(ImageView imageView, String str) {
            if (imageView != null) {
                if (y.b(str)) {
                    imageView.setVisibility(8);
                    return;
                }
                try {
                    imageView.setVisibility(0);
                    s.g(imageView.getContext(), str, imageView);
                } catch (Exception e) {
                    e.getMessage();
                    imageView.setVisibility(8);
                }
            }
        }

        private void setTextColor(TextView textView, TextView textView2, TextView textView3, TextView textView4, int i) {
            if (textView != null) {
                textView.setTextColor(i);
            }
            if (textView2 != null) {
                textView2.setTextColor(i);
            }
            if (textView3 != null) {
                textView3.setTextColor(i);
            }
            if (textView4 != null) {
                textView4.setTextColor(i);
            }
        }

        private void updateFirstTicketIndex() {
            int i = 0;
            for (Entitlement entitlement : this.entitlements) {
                if (entitlement.getType() == Entitlement.Type.TICKET || entitlement.getType() == Entitlement.Type.ANNUAL_PASS || entitlement.getType() == Entitlement.Type.THEATRE_TICKET || entitlement.getType() == Entitlement.Type.DATED_THEME_TICKET || entitlement.getType() == Entitlement.Type.TICKET_ORDER || entitlement.getType() == Entitlement.Type.WDW_ENTITLEMENT || entitlement.getType() == Entitlement.Type.MAIN_ENTRANCE_PASS) {
                    this.firstTicketIndex = i;
                    return;
                }
                i++;
            }
        }

        private static Spannable useCountSpannableString(String str) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            Matcher matcher = Pattern.compile("\\d+").matcher(str);
            while (matcher.find()) {
                spannableStringBuilder.setSpan(new StyleSpan(1), matcher.start(), matcher.end(), 33);
            }
            return spannableStringBuilder;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            View view = (View) obj;
            viewGroup.removeView(view);
            this.recycledViewsStack.push(view);
        }

        public int getCount() {
            return this.entitlements.size();
        }

        public int getItemPosition(Object obj) {
            return -2;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == ((View) obj);
        }

        public void notifyDataSetChanged() {
            updateFirstTicketIndex();
            super.notifyDataSetChanged();
        }

        public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
            EntitlementViewPagerAdapter entitlementViewPagerAdapter;
            super.setPrimaryItem(viewGroup, i, obj);
            View viewFindViewById = this.pager.getRootView().findViewById(R.id.policy_barcode_separator);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            if (this.isBarcodeBelowPoliciesRelocationEnabled && initBarcodeBelowPoliciesViewsIfNeeded()) {
                LinearLayout linearLayout = this.ticketUsagePolicyLayout;
                boolean z = linearLayout != null && linearLayout.isShown();
                this.barcodeBelowPoliciesLayoutGroup.setVisibility(this.isTicketsAndPassesBarcodeEnabled ? 0 : 8);
                if (this.isTicketsAndPassesBarcodeEnabled) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(z ? 0 : 8);
                    }
                    Entitlement entitlement = this.entitlements.get(i);
                    Context context = this.pager.getContext();
                    String entitlementId = ((entitlement instanceof AnnualPassEntitlement) || (entitlement instanceof MainEntrancePassEntitlement) || (entitlement instanceof TicketEntitlement)) ? entitlement.getEntitlementId() : "";
                    String str = entitlementId;
                    String entitlementCarouselString = this.couchbaseResourceManager.getEntitlementCarouselString("resortPackageEntitlementLabel");
                    boolean zEquals = "BLOCKED".equals(entitlement.getStatus());
                    boolean zIsInHideBarcodeList = isInHideBarcodeList(entitlement);
                    boolean z2 = (y.b(str) || str.trim().length() == 0) ? false : true;
                    boolean z3 = z2 && (!zEquals || this.isBlockedPassesBarcodeEnabled) && !zIsInHideBarcodeList;
                    if (z2 && !z3) {
                        this.barcodeBelowPoliciesImageFrameLayout.setVisibility(8);
                        this.barcodeBelowPoliciesResortPackageText.setVisibility(8);
                    }
                    if (z2) {
                        this.barcodeBelowPoliciesNumber.setVisibility(0);
                        this.barcodeBelowPoliciesResortPackageText.setVisibility(8);
                        this.barcodeBelowPoliciesNumber.setText(str);
                        TextView textView = this.barcodeBelowPoliciesNumber;
                        textView.setContentDescription(context.getString(R.string.tickets_and_passes_barcode_number_accessibility, TicketsAndPassesAccessibilityUtil.getTextWithIndividualDigits(textView.getText().toString())));
                        entitlementViewPagerAdapter = this;
                        entitlementViewPagerAdapter.setBarcodeImage(str, this.barcodeBelowPoliciesImage, this.barcodeBelowPoliciesImageFrameLayout, zEquals, zIsInHideBarcodeList);
                    } else {
                        entitlementViewPagerAdapter = this;
                        entitlementViewPagerAdapter.barcodeBelowPoliciesNumber.setVisibility(8);
                        entitlementViewPagerAdapter.barcodeBelowPoliciesNumber.setText((CharSequence) null);
                        entitlementViewPagerAdapter.barcodeBelowPoliciesImageFrameLayout.setVisibility(8);
                        entitlementViewPagerAdapter.barcodeBelowPoliciesResortPackageText.setVisibility(0);
                        entitlementViewPagerAdapter.barcodeBelowPoliciesResortPackageText.setText(entitlementCarouselString);
                    }
                    entitlementViewPagerAdapter.applyBottomBarcodeDescription(z3);
                }
            }
        }

        /* JADX INFO: renamed from: instantiateItem, reason: merged with bridge method [inline-methods] */
        public View m67instantiateItem(ViewGroup viewGroup, int i) {
            EntitlementViewPagerAdapter entitlementViewPagerAdapter;
            ViewGroup viewGroup2;
            View passesView;
            Entitlement entitlement = this.entitlements.get(i);
            if (this.disneyThemePark != DisneyThemePark.WDW) {
                entitlementViewPagerAdapter = this;
                viewGroup2 = viewGroup;
                switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[entitlement.getType().ordinal()]) {
                    case 1:
                    case 2:
                        passesView = entitlementViewPagerAdapter.getPassesView(viewGroup2, entitlement, i, entitlementViewPagerAdapter.isFastPassEnabled ? R.layout.single_item_card_box_adapter_ticket_and_pass_view_generic : R.layout.single_item_card_box_adapter_pass_avatar_view_dlr, entitlementViewPagerAdapter.isTicketsAndPassesBarcodeEnabled, entitlementViewPagerAdapter.isBlockedPassesBarcodeEnabled);
                        break;
                    case 3:
                        passesView = entitlementViewPagerAdapter.getGenericTicketsAndPassesView(viewGroup2, entitlement, i, R.layout.single_item_card_box_adapter_ticket_and_pass_view_generic, entitlementViewPagerAdapter.isTicketsAndPassesBarcodeEnabled);
                        break;
                    case 4:
                        passesView = entitlementViewPagerAdapter.getDatedTicketView(viewGroup2, entitlement, i);
                        break;
                    case 5:
                        passesView = entitlementViewPagerAdapter.getTheatreTicketView(viewGroup2, entitlement, i);
                        break;
                    case 6:
                        passesView = entitlementViewPagerAdapter.getTicketOrderView(viewGroup2, entitlement, i);
                        break;
                    default:
                        passesView = null;
                        break;
                }
            } else {
                entitlementViewPagerAdapter = this;
                viewGroup2 = viewGroup;
                passesView = entitlementViewPagerAdapter.getGenericTicketsAndPassesView(viewGroup2, entitlement, i, R.layout.single_item_card_box_adapter_ticket_and_pass_view_generic, this.isTicketsAndPassesBarcodeEnabled);
            }
            if (entitlementViewPagerAdapter.disneyThemePark == DisneyThemePark.DLR && passesView != null && entitlementViewPagerAdapter.isTep3Enabled) {
                LinearLayout linearLayout = (LinearLayout) passesView.findViewById(R.id.valid_info_view_layout_group);
                LinearLayout linearLayout2 = (LinearLayout) passesView.findViewById(R.id.valid_days_remaining_layout_group);
                boolean z = entitlement instanceof TicketEntitlement;
                if (((entitlement instanceof MainEntrancePassEntitlement) || (entitlement instanceof AnnualPassEntitlement)) && linearLayout2 != null) {
                    linearLayout2.setVisibility(entitlement.isBundle() ? 8 : linearLayout2.getVisibility());
                } else if (z && linearLayout != null) {
                    linearLayout.setVisibility(entitlement.isBundle() ? 8 : 0);
                }
            }
            viewGroup2.addView(passesView);
            passesView.setTag(R.id.view_tag, entitlement);
            return passesView;
        }
    }

    public interface OnSeeImportantDetailsClickedListener {
        void onClick();
    }

    private static class PassesEntitlementViewHolder {
        TextView addOnsName;
        TextView ageGroup;
        ImageView avatarImage;
        ImageView barcodeImage;
        TextView barcodeNum;
        TextView barcodeValidDate;
        TextView barcodeValidityText;
        ImageView bottomBrickImage;
        TextView cardName;
        TextView daysRemaining;
        CardView entitlementBrick;
        FrameLayout frameLayoutBarcodeImage;
        LinearLayout layoutBarcodeImage;
        LinearLayout layoutPaperTicketRequiredMessage;
        LinearLayout layoutParkEntryMessage;
        View layoutPassHeader;
        LinearLayout layoutValidDaysRemaining;
        LinearLayout layoutValidTicketDates;
        TextView ownerName;
        TextView paperTicketRequiredDescription;
        TextView paperTicketRequiredTitle;
        TextView parkEntryDescription;
        TextView parkEntryTitle;
        TextView remainingLabel;
        TextView resortPackageText;
        ImageView topBrickImage;
        TextView useCount;

        public void clean() {
            this.ownerName.setText((CharSequence) null);
            this.cardName.setText((CharSequence) null);
            this.addOnsName.setText((CharSequence) null);
            this.ageGroup.setText((CharSequence) null);
            this.daysRemaining.setText((CharSequence) null);
            this.barcodeValidityText.setText((CharSequence) null);
            this.barcodeValidDate.setText((CharSequence) null);
            this.barcodeImage.setImageDrawable(null);
            this.barcodeNum.setText((CharSequence) null);
            this.resortPackageText.setText((CharSequence) null);
            this.layoutPassHeader.setBackgroundColor(0);
            this.topBrickImage.setImageDrawable(null);
            this.bottomBrickImage.setImageDrawable(null);
            ImageView imageView = this.avatarImage;
            if (imageView != null) {
                imageView.setImageDrawable(null);
            }
        }

        private PassesEntitlementViewHolder() {
        }
    }

    private static class TheatreTicketViewHolder {
        ImageView barcodeImage;
        TextView barcodeNum;
        LinearLayout layoutTicketHeader;
        TextView playDate;
        TextView playTitle;
        TextView sectionName;

        public void clean() {
            this.layoutTicketHeader.setBackgroundColor(0);
            this.playTitle.setText((CharSequence) null);
            this.playDate.setText((CharSequence) null);
            this.sectionName.setText((CharSequence) null);
            this.barcodeImage.setImageDrawable(null);
            this.barcodeNum.setText((CharSequence) null);
        }

        private TheatreTicketViewHolder() {
        }
    }

    private static class TicketOrderViewHolder {
        TextView confirmationNumber;
        LinearLayout layoutTicketHeader;
        TextView ownerName;
        TextView partyMix;
        TextView reminderText;
        TextView ticketDate;

        public void clean() {
            this.layoutTicketHeader.setBackgroundColor(0);
            this.ownerName.setText((CharSequence) null);
            this.ticketDate.setText((CharSequence) null);
            this.confirmationNumber.setText((CharSequence) null);
            this.partyMix.setText((CharSequence) null);
            this.reminderText.setText((CharSequence) null);
        }

        private TicketOrderViewHolder() {
        }
    }

    private static class TicketsAndPassesEntitlementViewHolder {
        TextView addOnsName;
        TextView ageGroup;
        ImageView barcodeImage;
        TextView barcodeNum;
        TextView barcodeValidDate;
        TextView barcodeValidityText;
        ImageView bottomBrickImage;
        TextView cardName;
        CardView entitlementBrick;
        FrameLayout frameLayoutBarcodeImage;
        LinearLayout layoutBarcodeImage;
        LinearLayout layoutIndividualGatesOgaValidDaysRemaining;
        LinearLayout layoutIndividualGatesThemeParkValidDaysRemaining;
        LinearLayout layoutIndividualGatesWaterParkValidDaysRemaining;
        LinearLayout layoutOgaValidVisitsRemaining;
        LinearLayout layoutParkHours;
        View layoutPassHeader;
        LinearLayout layoutValidDaysRemaining;
        LinearLayout layoutValidTicketDates;
        LinearLayout layoutWpsOgaValidVisitsRemaining;
        TextView ogaLabel;
        TextView ogaVisitsRemaining;
        TextView ownerName;
        TextView parkHoursLabel;
        TextView parkHoursValue;
        TextView resortPackageText;
        TextView seeImportantDetails;
        TextView themeParksDaysRemaining;
        TextView themeParksLabel;
        ImageView topBrickImage;
        TextView wpsOgaLabel;
        TextView wpsOgaVisitsRemaining;

        public void clean() {
            this.ownerName.setText((CharSequence) null);
            this.cardName.setText((CharSequence) null);
            this.addOnsName.setText((CharSequence) null);
            this.ageGroup.setText((CharSequence) null);
            this.themeParksLabel.setText((CharSequence) null);
            this.themeParksDaysRemaining.setText((CharSequence) null);
            this.wpsOgaLabel.setText((CharSequence) null);
            this.wpsOgaVisitsRemaining.setText((CharSequence) null);
            this.ogaLabel.setText((CharSequence) null);
            this.ogaVisitsRemaining.setText((CharSequence) null);
            this.barcodeValidityText.setText((CharSequence) null);
            this.barcodeValidDate.setText((CharSequence) null);
            this.barcodeImage.setImageDrawable(null);
            this.barcodeNum.setText((CharSequence) null);
            this.resortPackageText.setText((CharSequence) null);
            this.layoutPassHeader.setBackgroundColor(0);
            this.seeImportantDetails.setText((CharSequence) null);
            this.topBrickImage.setImageDrawable(null);
            this.bottomBrickImage.setImageDrawable(null);
        }

        private TicketsAndPassesEntitlementViewHolder() {
        }
    }

    public EntitlementViewPager(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        this.time = getContext().getApplicationContext().getTicketsAndPassesComponent().getTime();
        setClipToPadding(false);
    }

    public void notifyDataSetChanged() {
        com.google.common.base.s.t(this.adapter, "adapter is null: call setData() before notifyDataSetChanged()");
        this.adapter.notifyDataSetChanged();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.swipeEnabled) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                e.getMessage();
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int count = this.adapter.getCount();
        if (childCount == 0 && count != 0) {
            super.onMeasure(i, i2);
        }
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = childAt.getMeasuredHeight();
            if (measuredHeight > i3) {
                i3 = measuredHeight;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.swipeEnabled) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setData(CouchbaseResourceManager couchbaseResourceManager, List<Entitlement> list, DisneyThemePark disneyThemePark, boolean z, boolean z2, OnSeeImportantDetailsClickedListener onSeeImportantDetailsClickedListener, boolean z3, boolean z4, ParkHoursScheduleRepository parkHoursScheduleRepository, boolean z5) {
        this.adapter = new EntitlementViewPagerAdapter(this, list, this.time, new Picasso.Builder(getContext()).addRequestHandler(new BarcodeRequestHandler(new df0.d())).build(), disneyThemePark, z, z2, couchbaseResourceManager, onSeeImportantDetailsClickedListener, z3, z4, z5, parkHoursScheduleRepository);
        if (AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[disneyThemePark.ordinal()] != 1) {
            headerColorsArray = getResources().getStringArray(R.array.ticket_colors);
        } else {
            headerColorsArray = getResources().getStringArray(R.array.ticket_colors_for_ticket_orders);
        }
        setAdapter(this.adapter);
    }

    public void setSwipeEnabled(boolean z) {
        this.swipeEnabled = z;
    }

    public EntitlementViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.swipeEnabled = true;
        init();
    }
}
