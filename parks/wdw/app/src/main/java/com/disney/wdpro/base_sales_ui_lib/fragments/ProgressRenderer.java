package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.animation.ObjectAnimator;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.animation.LinearInterpolator;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.collect.n1;
import com.google.common.collect.o;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes34.dex */
public class ProgressRenderer implements Parcelable {
    public static final Parcelable.Creator<ProgressRenderer> CREATOR = new Parcelable.Creator<ProgressRenderer>() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.ProgressRenderer.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProgressRenderer createFromParcel(Parcel parcel) {
            return new ProgressRenderer(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProgressRenderer[] newArray(int i) {
            return new ProgressRenderer[i];
        }
    };
    private static final int DELAY_BETWEEN_MESSAGES = 5;
    private static final long INITIAL_DELAY = 600;
    private static final int MAX_LEVEL = 10000;
    private static final int PROGRESS_ANIMATION_DURATION = 700;
    private WeakReference<SalesBaseFragment> fragmentRef;
    private final Handler handler;
    private ObjectAnimator logoProgressAnimator;
    private LayerDrawable logoProgressLayerDrawable;
    private final n1<String, p<Integer>> progressShownMap;
    private final LinkedHashMap<String, ProgressSpinner> taskToProgressSpinnerMap;
    private final o<p<Integer>, ProgressRunnable> textIdToProgressRunnableMap;

    private final class ProgressRunnable implements Runnable {
        private final ProgressDisplayType progressDisplayType;
        private final String taskName;
        private final p<Integer> textResourceId;

        public boolean equals(Object obj) {
            if (obj instanceof ProgressRunnable) {
                return com.google.common.base.o.a(this.textResourceId, ((ProgressRunnable) obj).textResourceId);
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.o.b(this.textResourceId);
        }

        @Override // java.lang.Runnable
        public void run() {
            SalesBaseFragment salesBaseFragment = (SalesBaseFragment) ProgressRenderer.this.fragmentRef.get();
            if (salesBaseFragment == null || salesBaseFragment.getActivity() == null) {
                return;
            }
            ProgressDisplayType progressDisplayType = this.progressDisplayType;
            if (progressDisplayType == ProgressDisplayType.USE_PROGRESS_LOADER_BLOCKING) {
                if (this.textResourceId.d()) {
                    salesBaseFragment.showProgressLoaderBlocking(this.textResourceId.c());
                } else {
                    salesBaseFragment.showProgressLoaderBlocking();
                }
            } else if (progressDisplayType == ProgressDisplayType.USE_PROGRESS_DIALOG_BLOCKING) {
                if (this.textResourceId.d()) {
                    salesBaseFragment.showProgressDialogBlocking(this.textResourceId.c().intValue());
                } else {
                    salesBaseFragment.showProgressDialogBlocking();
                }
            } else if (progressDisplayType == ProgressDisplayType.USE_PROGRESS_LOADER_NON_BLOCKING) {
                if (this.textResourceId.d()) {
                    salesBaseFragment.showProgressLoaderNonBlocking(this.textResourceId.c());
                } else {
                    salesBaseFragment.showProgressLoaderNonBlocking();
                }
            } else if (progressDisplayType == ProgressDisplayType.USE_PROGRESS_ACTION_BAR_NON_BLOCKING) {
                ProgressRenderer.this.setActionBarLogoProgressVisibility(true);
            }
            ProgressRenderer.this.progressShownMap.put(this.taskName, this.textResourceId);
        }

        public String toString() {
            SalesBaseFragment salesBaseFragment = (SalesBaseFragment) ProgressRenderer.this.fragmentRef.get();
            return (salesBaseFragment == null || !this.textResourceId.d()) ? super.toString() : salesBaseFragment.getString(this.textResourceId.c().intValue());
        }

        private ProgressRunnable(String str, Integer num, ProgressDisplayType progressDisplayType) {
            this.taskName = str;
            this.textResourceId = p.b(num);
            this.progressDisplayType = progressDisplayType;
        }
    }

    public static final class ProgressSpinner implements Serializable {
        private static final long serialVersionUID = 1;
        private Long delayBetweenMessagesMillis;
        private Long initialDelayMillis;
        private List<Integer> messageIds;
        private ProgressDisplayType progressDisplayType;
        private String taskName;

        ProgressSpinner(String str, ProgressDisplayType progressDisplayType, List<Integer> list, Long l, Long l2) {
            this.taskName = (String) s.t(str, "taskName == null");
            this.progressDisplayType = progressDisplayType == null ? ProgressDisplayType.USE_PROGRESS_LOADER_NON_BLOCKING : progressDisplayType;
            this.messageIds = list != null ? new ArrayList(list) : new ArrayList();
            this.initialDelayMillis = Long.valueOf(l != null ? l.longValue() : 600L);
            if (this.messageIds.isEmpty()) {
                return;
            }
            this.delayBetweenMessagesMillis = Long.valueOf(l2 != null ? l2.longValue() : TimeUnit.SECONDS.toMillis(5L));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Long getDelayBetweenMessagesMillis() {
            return this.delayBetweenMessagesMillis;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ProgressDisplayType getDisplayType() {
            return this.progressDisplayType;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Long getInitialDelayMillis() {
            return this.initialDelayMillis;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<Integer> getMessageIds() {
            return this.messageIds;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getTaskName() {
            return this.taskName;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageIds(List<Integer> list) {
            this.messageIds = list;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ProgressSpinner) {
                return com.google.common.base.o.a(this.taskName, ((ProgressSpinner) obj).taskName);
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.o.b(this.taskName);
        }

        public String toString() {
            return String.format("Progress Spinner for %s.", this.taskName);
        }
    }

    ProgressRenderer(SalesBaseFragment salesBaseFragment) {
        this.fragmentRef = new WeakReference<>((SalesBaseFragment) s.t(salesBaseFragment, "fragment can not be null"));
        this.progressShownMap = n1.S();
        this.taskToProgressSpinnerMap = t1.x();
        this.textIdToProgressRunnableMap = o.K();
        this.handler = new Handler(Looper.getMainLooper());
        setupLogoProgressAnimator(this.fragmentRef.get());
    }

    private void removeCallbacks(ProgressSpinner progressSpinner) {
        List messageIds = progressSpinner.getMessageIds();
        List listI = q1.i();
        if (messageIds.isEmpty()) {
            listI = this.textIdToProgressRunnableMap.get((Object) p.a());
        } else {
            Iterator it = messageIds.iterator();
            while (it.hasNext()) {
                listI.addAll(this.textIdToProgressRunnableMap.get((Object) p.b((Integer) it.next())));
            }
        }
        Iterator it2 = listI.iterator();
        while (it2.hasNext()) {
            this.handler.removeCallbacks((ProgressRunnable) it2.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionBarLogoProgressVisibility(boolean z) {
        ObjectAnimator objectAnimator;
        SalesBaseFragment salesBaseFragment = this.fragmentRef.get();
        if (salesBaseFragment == null || salesBaseFragment.getActivity() == null || salesBaseFragment.getActivity().getActionBar() == null || (objectAnimator = this.logoProgressAnimator) == null) {
            return;
        }
        if (!z) {
            if (objectAnimator.isStarted()) {
                this.logoProgressAnimator.end();
            }
            salesBaseFragment.getActivity().getActionBar().setLogo(R.drawable.ts_logo_app);
        } else {
            salesBaseFragment.getActivity().getActionBar().setLogo(this.logoProgressLayerDrawable);
            if (this.logoProgressAnimator.isStarted()) {
                return;
            }
            this.logoProgressAnimator.start();
        }
    }

    private void setupLogoProgressAnimator(SalesBaseFragment salesBaseFragment) {
        LayerDrawable layerDrawable = (LayerDrawable) salesBaseFragment.getActivity().getResources().getDrawable(R.drawable.ts_indeterminate_logo_progress);
        this.logoProgressLayerDrawable = layerDrawable;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((RotateDrawable) layerDrawable.findDrawableByLayerId(R.id.progress_ring_mickey), "level", 0, MAX_LEVEL);
        this.logoProgressAnimator = objectAnimatorOfInt;
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        this.logoProgressAnimator.setDuration(700L);
        this.logoProgressAnimator.setRepeatCount(-1);
    }

    void addProgressForTask(ProgressSpinner progressSpinner) {
        this.taskToProgressSpinnerMap.put(progressSpinner.getTaskName(), progressSpinner);
    }

    void cancelProgressRunnables() {
        Iterator<String> it = this.taskToProgressSpinnerMap.keySet().iterator();
        while (it.hasNext()) {
            removeCallbacks(this.taskToProgressSpinnerMap.get(it.next()));
        }
    }

    public void cleanup() {
        this.taskToProgressSpinnerMap.clear();
        this.progressShownMap.clear();
        this.textIdToProgressRunnableMap.clear();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    void hideAllProgressIndicators() {
        SalesBaseFragment salesBaseFragment = this.fragmentRef.get();
        if (salesBaseFragment == null || salesBaseFragment.getActivity() == null) {
            return;
        }
        salesBaseFragment.hideProgressLoaderBlocking();
        salesBaseFragment.hideProgressLoaderNonBlocking();
        salesBaseFragment.hideProgressDialogBlocking();
        setActionBarLogoProgressVisibility(false);
    }

    void removeDisplayedProgress() {
        ProgressSpinner progressSpinner;
        for (String str : this.progressShownMap.keySet()) {
            Iterator it = this.progressShownMap.get(str).iterator();
            while (it.hasNext()) {
                p pVar = (p) it.next();
                if (pVar.d() && it.hasNext() && (progressSpinner = this.taskToProgressSpinnerMap.get(str)) != null) {
                    List messageIds = progressSpinner.getMessageIds();
                    messageIds.remove(pVar.c());
                    progressSpinner.setMessageIds(messageIds);
                    this.taskToProgressSpinnerMap.put(str, progressSpinner);
                }
            }
        }
    }

    void removeProgressForTask(String str) {
        ProgressSpinner progressSpinner = this.taskToProgressSpinnerMap.get(str);
        if (progressSpinner != null) {
            removeCallbacks(progressSpinner);
            List messageIds = progressSpinner.getMessageIds();
            if (messageIds.isEmpty()) {
                this.textIdToProgressRunnableMap.remove(p.a(), progressSpinner);
            } else {
                Iterator it = messageIds.iterator();
                while (it.hasNext()) {
                    this.textIdToProgressRunnableMap.d(p.b((Integer) it.next()));
                }
            }
        }
        this.taskToProgressSpinnerMap.remove(str);
        this.progressShownMap.d(str);
    }

    void setFragment(SalesBaseFragment salesBaseFragment) {
        this.fragmentRef = new WeakReference<>(salesBaseFragment);
    }

    void showProgressForTask(String str) {
        ProgressSpinner progressSpinner = this.taskToProgressSpinnerMap.get(str);
        if (progressSpinner == null) {
            return;
        }
        List<Integer> messageIds = progressSpinner.getMessageIds();
        long jLongValue = progressSpinner.getInitialDelayMillis().longValue();
        Long delayBetweenMessagesMillis = progressSpinner.getDelayBetweenMessagesMillis();
        if (delayBetweenMessagesMillis == null) {
            messageIds.size();
        }
        if (messageIds.isEmpty()) {
            ProgressRunnable progressRunnable = new ProgressRunnable(str, null, progressSpinner.getDisplayType());
            this.textIdToProgressRunnableMap.put(p.a(), progressRunnable);
            this.handler.postDelayed(progressRunnable, jLongValue);
            return;
        }
        for (Integer num : messageIds) {
            p pVarB = p.b(num);
            ProgressRunnable progressRunnable2 = new ProgressRunnable(str, num, progressSpinner.getDisplayType());
            this.textIdToProgressRunnableMap.put(pVarB, progressRunnable2);
            this.handler.postDelayed(progressRunnable2, jLongValue);
            if (delayBetweenMessagesMillis != null) {
                jLongValue += delayBetweenMessagesMillis.longValue();
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.taskToProgressSpinnerMap.keySet().iterator();
        while (it.hasNext()) {
            List messageIds = this.taskToProgressSpinnerMap.get(it.next()).getMessageIds();
            if (messageIds.isEmpty()) {
                sb.append("DEFAULT");
                sb.append(", ");
            } else {
                Iterator it2 = messageIds.iterator();
                while (it2.hasNext()) {
                    sb.append((Integer) it2.next());
                    sb.append(", ");
                }
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.progressShownMap);
        parcel.writeSerializable(this.taskToProgressSpinnerMap);
    }

    ProgressRenderer(Parcel parcel) {
        ProgressRenderer progressRenderer;
        this.progressShownMap = (n1) parcel.readSerializable();
        LinkedHashMap<String, ProgressSpinner> linkedHashMap = (LinkedHashMap) parcel.readSerializable();
        this.taskToProgressSpinnerMap = linkedHashMap;
        this.fragmentRef = new WeakReference<>(null);
        this.handler = new Handler(Looper.getMainLooper());
        this.textIdToProgressRunnableMap = o.K();
        for (String str : linkedHashMap.keySet()) {
            ProgressSpinner progressSpinner = this.taskToProgressSpinnerMap.get(str);
            List<Integer> messageIds = progressSpinner.getMessageIds();
            if (messageIds.isEmpty()) {
                progressRenderer = this;
                this.textIdToProgressRunnableMap.put(p.a(), new ProgressRunnable(str, null, progressSpinner.getDisplayType()));
            } else {
                progressRenderer = this;
                for (Integer num : messageIds) {
                    progressRenderer.textIdToProgressRunnableMap.put(p.b(num), new ProgressRunnable(str, num, progressSpinner.getDisplayType()));
                }
            }
            this = progressRenderer;
        }
        this.removeDisplayedProgress();
    }
}
