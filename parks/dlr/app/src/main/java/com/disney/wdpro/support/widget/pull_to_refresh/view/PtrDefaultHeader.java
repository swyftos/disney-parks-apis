package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.m;
import h70.g;
import h70.i;
import h70.l;
import h70.n;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PtrDefaultHeader extends FrameLayout implements e80.c {
    private static final long DELAY_TIME = 1000;
    private static final int HOURS_TO_DAYS = 24;
    private static final long MILLISECONDS_TO_SECONDS = 1000;
    private static final int MINUTES_TO_HOURS = 60;
    private static final String PTR_LAST_UPDATE_KEY = "ptr_classic_last_update";
    private static final int SECONDS_TO_MINUTES = 60;
    private RotateAnimation flipAnimation;
    private TextView lastUpdateTextView;
    private long lastUpdateTime;
    public String lastUpdateTimeKey;
    private final a lastUpdateTimeUpdater;
    private View progressBar;
    private RotateAnimation reverseFlipAnimation;
    private int rotateAniTime;
    private View rotateView;
    private final SimpleDateFormat sDataFormat;
    private boolean shouldShowLastUpdate;
    private TextView titleTextView;

    private class a implements Runnable {
        private boolean mRunning;

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            if (TextUtils.isEmpty(PtrDefaultHeader.this.lastUpdateTimeKey)) {
                return;
            }
            this.mRunning = true;
            run();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            this.mRunning = false;
            PtrDefaultHeader.this.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            PtrDefaultHeader.this.h();
            if (this.mRunning) {
                PtrDefaultHeader.this.postDelayed(this, 1000L);
            }
        }

        private a() {
            this.mRunning = false;
        }
    }

    public PtrDefaultHeader(Context context) {
        super(context);
        this.rotateAniTime = 150;
        this.lastUpdateTime = -1L;
        this.sDataFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.lastUpdateTimeUpdater = new a();
        f(null);
    }

    private void b() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.flipAnimation = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.flipAnimation.setDuration(this.rotateAniTime);
        this.flipAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.reverseFlipAnimation = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.reverseFlipAnimation.setDuration(this.rotateAniTime);
        this.reverseFlipAnimation.setFillAfter(true);
    }

    private void c(PtrBaseContainer ptrBaseContainer) {
        this.titleTextView.setVisibility(0);
        if (ptrBaseContainer.isPullToRefresh()) {
            this.titleTextView.setText(m.a(getResources().getString(l.ptr_pull_down_to_refresh)));
        } else {
            this.titleTextView.setText(m.a(getResources().getString(l.ptr_pull_down)));
        }
    }

    private void d(PtrBaseContainer ptrBaseContainer) {
        if (ptrBaseContainer.isPullToRefresh()) {
            return;
        }
        this.titleTextView.setVisibility(0);
        this.titleTextView.setText(m.a(getContext().getString(l.ptr_release_to_refresh)));
    }

    private void e() {
        this.rotateView.clearAnimation();
        this.rotateView.setVisibility(4);
    }

    private void g() {
        e();
        this.progressBar.setVisibility(4);
    }

    private String getLastUpdateTime() {
        if (this.lastUpdateTime == -1 && !TextUtils.isEmpty(this.lastUpdateTimeKey)) {
            this.lastUpdateTime = getContext().getSharedPreferences(PTR_LAST_UPDATE_KEY, 0).getLong(this.lastUpdateTimeKey, -1L);
        }
        if (this.lastUpdateTime == -1) {
            return null;
        }
        long time = new Date().getTime() - this.lastUpdateTime;
        int i = (int) (time / 1000);
        if (time < 0 || i <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m.a(getContext().getString(l.ptr_last_update)));
        if (i < 60) {
            sb.append(i + m.a(getContext().getString(l.ptr_seconds_ago)));
        } else {
            int i2 = i / 60;
            if (i2 > 60) {
                int i3 = i2 / 60;
                if (i3 > HOURS_TO_DAYS) {
                    sb.append(this.sDataFormat.format(new Date(this.lastUpdateTime)));
                } else {
                    sb.append(i3 + m.a(getContext().getString(l.ptr_hours_ago)));
                }
            } else {
                sb.append(i2 + m.a(getContext().getString(l.ptr_minutes_ago)));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (TextUtils.isEmpty(this.lastUpdateTimeKey) || !this.shouldShowLastUpdate) {
            this.lastUpdateTextView.setVisibility(8);
            return;
        }
        String lastUpdateTime = getLastUpdateTime();
        if (TextUtils.isEmpty(lastUpdateTime)) {
            this.lastUpdateTextView.setVisibility(8);
        } else {
            this.lastUpdateTextView.setVisibility(0);
            this.lastUpdateTextView.setText(lastUpdateTime);
        }
    }

    protected void f(AttributeSet attributeSet) {
        this.rotateAniTime = getContext().obtainStyledAttributes(attributeSet, n.PtrClassicHeader, 0, 0).getInt(n.PtrClassicHeader_ptr_rotate_ani_time, this.rotateAniTime);
        b();
        View viewInflate = LayoutInflater.from(getContext()).inflate(i.ptr_classic_default_header, this);
        this.rotateView = viewInflate.findViewById(g.ptr_classic_header_rotate_view);
        this.titleTextView = (TextView) viewInflate.findViewById(g.ptr_classic_header_rotate_view_header_title);
        this.lastUpdateTextView = (TextView) viewInflate.findViewById(g.ptr_classic_header_rotate_view_header_last_update);
        this.progressBar = viewInflate.findViewById(g.ptr_classic_header_rotate_view_progressbar);
        g();
    }

    @Override // e80.c
    public void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, com.disney.wdpro.support.widget.pull_to_refresh.indicator.a aVar) {
        int offsetToRefresh = ptrBaseContainer.getOffsetToRefresh();
        int iC = aVar.c();
        int iD = aVar.d();
        if (z && b == 2) {
            if (iC < offsetToRefresh && iD >= offsetToRefresh) {
                c(ptrBaseContainer);
                View view = this.rotateView;
                if (view != null) {
                    view.clearAnimation();
                    this.rotateView.startAnimation(this.reverseFlipAnimation);
                    return;
                }
                return;
            }
            if (iC <= offsetToRefresh || iD > offsetToRefresh) {
                return;
            }
            d(ptrBaseContainer);
            View view2 = this.rotateView;
            if (view2 != null) {
                view2.clearAnimation();
                this.rotateView.startAnimation(this.flipAnimation);
            }
        }
    }

    @Override // e80.c
    public void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer) {
        this.shouldShowLastUpdate = false;
        e();
        this.progressBar.setVisibility(0);
        this.titleTextView.setVisibility(0);
        this.titleTextView.setText(m.a(getContext().getString(l.ptr_refreshing)));
        h();
        this.lastUpdateTimeUpdater.d();
    }

    @Override // e80.c
    public void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer) {
        e();
        this.progressBar.setVisibility(4);
        this.titleTextView.setVisibility(0);
        this.titleTextView.setText(m.a(getResources().getString(l.ptr_refresh_complete)));
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(PTR_LAST_UPDATE_KEY, 0);
        if (TextUtils.isEmpty(this.lastUpdateTimeKey)) {
            return;
        }
        this.lastUpdateTime = new Date().getTime();
        sharedPreferences.edit().putLong(this.lastUpdateTimeKey, this.lastUpdateTime).commit();
    }

    @Override // e80.c
    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        this.shouldShowLastUpdate = true;
        h();
        this.lastUpdateTimeUpdater.c();
        this.progressBar.setVisibility(4);
        this.rotateView.setVisibility(0);
        this.titleTextView.setVisibility(0);
        if (ptrBaseContainer.isPullToRefresh()) {
            this.titleTextView.setText(m.a(getResources().getString(l.ptr_pull_down_to_refresh)));
        } else {
            this.titleTextView.setText(m.a(getResources().getString(l.ptr_pull_down)));
        }
    }

    @Override // e80.c
    public void onUIReset(PtrBaseContainer ptrBaseContainer) {
        g();
        this.shouldShowLastUpdate = true;
        h();
    }

    public void setLastUpdateTimeKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.lastUpdateTimeKey = str;
    }

    public void setLastUpdateTimeRelateObject(Object obj) {
        setLastUpdateTimeKey(obj.getClass().getName());
    }

    public void setRotateAniTime(int i) {
        if (i == this.rotateAniTime || i == 0) {
            return;
        }
        this.rotateAniTime = i;
        b();
    }
}
