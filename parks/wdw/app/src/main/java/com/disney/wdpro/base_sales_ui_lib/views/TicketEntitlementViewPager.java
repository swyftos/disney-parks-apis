package com.disney.wdpro.base_sales_ui_lib.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils;
import com.google.common.base.s;
import com.google.common.cache.d;
import com.google.zxing.g;
import com.google.zxing.v;
import com.google.zxing.w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import y4.l;

/* JADX INFO: loaded from: classes34.dex */
public class TicketEntitlementViewPager extends ViewPager {
    protected androidx.viewpager.widget.a adapter;

    protected static class TicketEntitlementViewPagerAdapter extends androidx.viewpager.widget.a {
        private static final int BARCODE_BITMAP_HEIGHT = 48;
        private static final int BARCODE_BITMAP_WIDTH = 240;
        private static final int MAX_NUMBER_OF_BAR_CODE_IMAGES = 20;
        private static final int NUMBER_OF_BARCODE_DIGITS_TO_DISPLAY = 4;
        private final com.google.common.cache.c<String, BitmapDrawable> cache;
        private List<Integer> headerBackgroundColors;
        private final Map<g, Integer> hints;
        private final v pdf417Writer;
        private List<TicketEntitlement> ticketEntitlements;

        public TicketEntitlementViewPagerAdapter(List<TicketEntitlement> list, List<Integer> list2) {
            s.e((list2 == null || list2.isEmpty()) ? false : true, "headerBackgroundColors == null or empty");
            this.ticketEntitlements = list;
            this.headerBackgroundColors = list2;
            this.cache = d.C().A(20L).a();
            this.pdf417Writer = new df0.d();
            HashMap map = new HashMap();
            this.hints = map;
            map.put(g.MARGIN, 2);
        }

        private Bitmap generateBarcodeImage(String str) {
            Bitmap bitmapCreateBitmap = null;
            try {
                qe0.b bVarA = this.pdf417Writer.a(str, com.google.zxing.a.PDF_417, BARCODE_BITMAP_WIDTH, BARCODE_BITMAP_HEIGHT, this.hints);
                bitmapCreateBitmap = Bitmap.createBitmap(BARCODE_BITMAP_WIDTH, BARCODE_BITMAP_HEIGHT, Bitmap.Config.ARGB_8888);
                for (int i = 0; i < BARCODE_BITMAP_WIDTH; i++) {
                    for (int i2 = 0; i2 < BARCODE_BITMAP_HEIGHT; i2++) {
                        bitmapCreateBitmap.setPixel(i, i2, bVarA.f(i, i2) ? -16777216 : -1);
                    }
                }
            } catch (w unused) {
            }
            return bitmapCreateBitmap;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            ((ViewPager) viewGroup).removeView((View) obj);
        }

        public int getCount() {
            return this.ticketEntitlements.size();
        }

        public int getItemPosition(Object obj) {
            return -2;
        }

        protected View getTicketView(LayoutInflater layoutInflater, ViewGroup viewGroup, TicketEntitlement ticketEntitlement, Integer num) {
            ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.dlr_ticket_sales_view_pager_ticket_barcode_item, viewGroup, false);
            TextView textView = (TextView) viewGroup2.findViewById(R.id.guest_name);
            TextView textView2 = (TextView) viewGroup2.findViewById(R.id.ticket_name);
            TextView textView3 = (TextView) viewGroup2.findViewById(R.id.ticket_caption);
            ImageView imageView = (ImageView) viewGroup2.findViewById(R.id.barcode_image);
            TextView textView4 = (TextView) viewGroup2.findViewById(R.id.barcode_id);
            LinearLayout linearLayout = (LinearLayout) viewGroup2.findViewById(R.id.ticket_header);
            StringBuilder sb = new StringBuilder();
            String barcodeId = ticketEntitlement.getBarcodeId();
            sb.append(ticketEntitlement.getGuestName());
            sb.append(viewGroup2.getContext().getString(R.string.ticket_sales_non_breaking_space));
            sb.append(barcodeId.substring(barcodeId.length() - 4));
            textView.setText(sb.toString());
            if (ticketEntitlement.getTicketName().d()) {
                textView2.setText(((DisplayNameMap.DisplayName) ticketEntitlement.getTicketName().c()).getPlainText());
            } else {
                textView2.setVisibility(8);
            }
            if (ticketEntitlement.getTicketCaption().d()) {
                textView3.setText(((DisplayNameMap.DisplayName) ticketEntitlement.getTicketCaption().c()).getPlainText());
            } else {
                textView3.setVisibility(8);
            }
            textView4.setText(barcodeId);
            textView4.setContentDescription(StringUtils.separate(barcodeId, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE));
            setBarcodeImage(ticketEntitlement.getBarcodeId(), imageView);
            linearLayout.setBackgroundResource(R.drawable.ts_ticket_header_rounded_top);
            ((GradientDrawable) linearLayout.getBackground()).setColor(num.intValue());
            return viewGroup2;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == ((View) obj);
        }

        protected final void setBarcodeImage(String str, ImageView imageView) {
            if (str != null) {
                BitmapDrawable bitmapDrawableE = this.cache.e(str);
                if (bitmapDrawableE != null) {
                    imageView.setImageDrawable(bitmapDrawableE);
                    return;
                }
                Bitmap bitmapGenerateBarcodeImage = generateBarcodeImage(str);
                if (bitmapGenerateBarcodeImage != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(imageView.getResources(), bitmapGenerateBarcodeImage);
                    this.cache.put(str, bitmapDrawable);
                    imageView.setImageDrawable(bitmapDrawable);
                }
            }
        }

        /* JADX INFO: renamed from: instantiateItem, reason: merged with bridge method [inline-methods] */
        public View m26instantiateItem(ViewGroup viewGroup, int i) {
            LayoutInflater layoutInflater = (LayoutInflater) viewGroup.getContext().getSystemService("layout_inflater");
            TicketEntitlement ticketEntitlement = this.ticketEntitlements.get(i);
            List<Integer> list = this.headerBackgroundColors;
            View ticketView = getTicketView(layoutInflater, viewGroup, ticketEntitlement, list.get(i % list.size()));
            viewGroup.addView(ticketView);
            return ticketView;
        }
    }

    public TicketEntitlementViewPager(Context context) {
        super(context);
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        setClipToPadding(false);
        r0.n0(this, new androidx.core.view.a() { // from class: com.disney.wdpro.base_sales_ui_lib.views.TicketEntitlementViewPager.1
            private boolean canScroll() {
                return TicketEntitlementViewPager.this.getAdapter() != null && TicketEntitlementViewPager.this.getAdapter().getCount() > 1;
            }

            public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                l lVarA = y4.b.a(accessibilityEvent);
                lVarA.d(canScroll());
                androidx.viewpager.widget.a adapter = TicketEntitlementViewPager.this.getAdapter();
                if (accessibilityEvent.getEventType() == 32768) {
                    sendAccessibilityEvent(TicketEntitlementViewPager.this, 16384);
                } else {
                    if (accessibilityEvent.getEventType() != 16384 || adapter == null) {
                        return;
                    }
                    lVarA.a(TicketEntitlementViewPager.this.getContext().getString(R.string.ticket_sales_cd_page_viewer_init_announcement, Integer.valueOf(TicketEntitlementViewPager.this.getCurrentItem() + 1), Integer.valueOf(adapter.getCount())));
                }
            }
        });
    }

    public void notifyDataSetChanged() {
        s.t(this.adapter, "adapter is null: call setData() before notifyDataSetChanged()");
        this.adapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i2) == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                childAt.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, 0));
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight = measuredHeight2;
                }
            }
            super.onMeasure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    public void setData(List<TicketEntitlement> list, List<Integer> list2) {
        TicketEntitlementViewPagerAdapter ticketEntitlementViewPagerAdapter = new TicketEntitlementViewPagerAdapter(list, list2);
        this.adapter = ticketEntitlementViewPagerAdapter;
        setAdapter(ticketEntitlementViewPagerAdapter);
    }

    public TicketEntitlementViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }
}
