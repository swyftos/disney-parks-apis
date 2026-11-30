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
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class PtrDefaultHeader extends FrameLayout implements PtrUIHandler {
    private static final long DELAY_TIME = 1000;
    private static final int HOURS_TO_DAYS = 24;
    private static final long MILLISECONDS_TO_SECONDS = 1000;
    private static final int MINUTES_TO_HOURS = 60;
    private static final String PTR_LAST_UPDATE_KEY = "ptr_classic_last_update";
    private static final int SECONDS_TO_MINUTES = 60;
    private static final SimpleDateFormat sDataFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private RotateAnimation flipAnimation;
    private TextView lastUpdateTextView;
    private long lastUpdateTime;
    public String lastUpdateTimeKey;
    private final LastUpdateTimeUpdater lastUpdateTimeUpdater;
    private View progressBar;
    private RotateAnimation reverseFlipAnimation;
    private int rotateAniTime;
    private View rotateView;
    private boolean shouldShowLastUpdate;
    private TextView titleTextView;

    public PtrDefaultHeader(Context context) {
        super(context);
        this.rotateAniTime = 150;
        this.lastUpdateTime = -1L;
        this.lastUpdateTimeUpdater = new LastUpdateTimeUpdater();
        initViews(null);
    }

    public PtrDefaultHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.rotateAniTime = 150;
        this.lastUpdateTime = -1L;
        this.lastUpdateTimeUpdater = new LastUpdateTimeUpdater();
        initViews(attrs);
    }

    public PtrDefaultHeader(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.rotateAniTime = 150;
        this.lastUpdateTime = -1L;
        this.lastUpdateTimeUpdater = new LastUpdateTimeUpdater();
        initViews(attrs);
    }

    protected void initViews(AttributeSet attrs) {
        this.rotateAniTime = getContext().obtainStyledAttributes(attrs, R.styleable.PtrClassicHeader, 0, 0).getInt(R.styleable.PtrClassicHeader_ptr_rotate_ani_time, this.rotateAniTime);
        buildAnimation();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ptr_classic_default_header, this);
        this.rotateView = viewInflate.findViewById(R.id.ptr_classic_header_rotate_view);
        this.titleTextView = (TextView) viewInflate.findViewById(R.id.ptr_classic_header_rotate_view_header_title);
        this.lastUpdateTextView = (TextView) viewInflate.findViewById(R.id.ptr_classic_header_rotate_view_header_last_update);
        this.progressBar = viewInflate.findViewById(R.id.ptr_classic_header_rotate_view_progressbar);
        resetView();
    }

    public void setRotateAniTime(int time) {
        if (time == this.rotateAniTime || time == 0) {
            return;
        }
        this.rotateAniTime = time;
        buildAnimation();
    }

    public void setLastUpdateTimeKey(String key) {
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.lastUpdateTimeKey = key;
    }

    public void setLastUpdateTimeRelateObject(Object object) {
        setLastUpdateTimeKey(object.getClass().getName());
    }

    private void buildAnimation() {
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

    private void resetView() {
        hideRotateView();
        this.progressBar.setVisibility(4);
    }

    private void hideRotateView() {
        this.rotateView.clearAnimation();
        this.rotateView.setVisibility(4);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIReset(PtrBaseContainer frame) {
        resetView();
        this.shouldShowLastUpdate = true;
        tryUpdateLastUpdateTime();
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshPrepare(PtrBaseContainer frame) {
        this.shouldShowLastUpdate = true;
        tryUpdateLastUpdateTime();
        this.lastUpdateTimeUpdater.start();
        this.progressBar.setVisibility(4);
        this.rotateView.setVisibility(0);
        this.titleTextView.setVisibility(0);
        if (frame.isPullToRefresh()) {
            this.titleTextView.setText(getResources().getString(R.string.ptr_pull_down_to_refresh));
        } else {
            this.titleTextView.setText(getResources().getString(R.string.ptr_pull_down));
        }
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshBegin(PtrBaseContainer frame) {
        this.shouldShowLastUpdate = false;
        hideRotateView();
        this.progressBar.setVisibility(0);
        this.titleTextView.setVisibility(0);
        this.titleTextView.setText(R.string.ptr_refreshing);
        tryUpdateLastUpdateTime();
        this.lastUpdateTimeUpdater.stop();
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIRefreshComplete(PtrBaseContainer frame) {
        hideRotateView();
        this.progressBar.setVisibility(4);
        this.titleTextView.setVisibility(0);
        this.titleTextView.setText(getResources().getString(R.string.ptr_refresh_complete));
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(PTR_LAST_UPDATE_KEY, 0);
        if (TextUtils.isEmpty(this.lastUpdateTimeKey)) {
            return;
        }
        this.lastUpdateTime = new Date().getTime();
        sharedPreferences.edit().putLong(this.lastUpdateTimeKey, this.lastUpdateTime).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryUpdateLastUpdateTime() {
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
        sb.append(getContext().getString(R.string.ptr_last_update));
        if (i < 60) {
            sb.append(i + getContext().getString(R.string.ptr_seconds_ago));
        } else {
            int i2 = i / 60;
            if (i2 > 60) {
                int i3 = i2 / 60;
                if (i3 > 24) {
                    sb.append(sDataFormat.format(new Date(this.lastUpdateTime)));
                } else {
                    sb.append(i3 + getContext().getString(R.string.ptr_hours_ago));
                }
            } else {
                sb.append(i2 + getContext().getString(R.string.ptr_minutes_ago));
            }
        }
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler
    public void onUIPositionChange(PtrBaseContainer frame, boolean isUnderTouch, byte status, PtrIndicator ptrIndicator) {
        int offsetToRefresh = frame.getOffsetToRefresh();
        int currentPosY = ptrIndicator.getCurrentPosY();
        int lastPosY = ptrIndicator.getLastPosY();
        if (isUnderTouch && status == 2) {
            if (currentPosY < offsetToRefresh && lastPosY >= offsetToRefresh) {
                crossRotateLineFromBottomUnderTouch(frame);
                View view = this.rotateView;
                if (view != null) {
                    view.clearAnimation();
                    this.rotateView.startAnimation(this.reverseFlipAnimation);
                    return;
                }
                return;
            }
            if (currentPosY <= offsetToRefresh || lastPosY > offsetToRefresh) {
                return;
            }
            crossRotateLineFromTopUnderTouch(frame);
            View view2 = this.rotateView;
            if (view2 != null) {
                view2.clearAnimation();
                this.rotateView.startAnimation(this.flipAnimation);
            }
        }
    }

    private void crossRotateLineFromTopUnderTouch(PtrBaseContainer frame) {
        if (frame.isPullToRefresh()) {
            return;
        }
        this.titleTextView.setVisibility(0);
        this.titleTextView.setText(R.string.ptr_release_to_refresh);
    }

    private void crossRotateLineFromBottomUnderTouch(PtrBaseContainer frame) {
        this.titleTextView.setVisibility(0);
        if (frame.isPullToRefresh()) {
            this.titleTextView.setText(getResources().getString(R.string.ptr_pull_down_to_refresh));
        } else {
            this.titleTextView.setText(getResources().getString(R.string.ptr_pull_down));
        }
    }

    private class LastUpdateTimeUpdater implements Runnable {
        private boolean mRunning;

        private LastUpdateTimeUpdater() {
            this.mRunning = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void start() {
            if (TextUtils.isEmpty(PtrDefaultHeader.this.lastUpdateTimeKey)) {
                return;
            }
            this.mRunning = true;
            run();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stop() {
            this.mRunning = false;
            PtrDefaultHeader.this.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            PtrDefaultHeader.this.tryUpdateLastUpdateTime();
            if (this.mRunning) {
                PtrDefaultHeader.this.postDelayed(this, 1000L);
            }
        }
    }
}
