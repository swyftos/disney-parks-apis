package com.newrelic.agent.android.sessionReplay;

import android.view.View;
import android.view.ViewGroup;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.ComposeChecker;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class ViewTouchHandler {
    private final SessionReplayConfiguration sessionReplayConfiguration;

    public ViewTouchHandler(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, View view) {
        for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }

    private boolean isViewContainsPoint(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i >= i3 && i <= view.getWidth() + i3 && i2 >= i4 && i2 <= view.getHeight() + i4;
    }

    public Object findViewAtCoords(View view, int i, int i2) {
        if (view == null || !isViewContainsPoint(view, i, i2)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                Object objFindViewAtCoords = findViewAtCoords(viewGroup.getChildAt(childCount), i, i2);
                if (objFindViewAtCoords != null) {
                    if (ComposeChecker.isComposeUsed(view.getContext()) && (objFindViewAtCoords instanceof View)) {
                        ((View) objFindViewAtCoords).getParent();
                    }
                    return objFindViewAtCoords;
                }
            }
        }
        return view;
    }

    public View getMaskedViewIfNeeded(View view, boolean z) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag();
        Object tag2 = view.getTag(R.id.newrelic_privacy);
        boolean z2 = true;
        boolean z3 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag) || ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag2) || (view.getTag() != null && this.sessionReplayConfiguration.shouldUnmaskViewTag(view.getTag().toString())) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), view);
        if (!ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag) && !ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag2) && ((view.getTag() == null || !this.sessionReplayConfiguration.shouldMaskViewTag(view.getTag().toString())) && !checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), view))) {
            z2 = false;
        }
        if ((!z || z3) && (z || !z2)) {
            return view;
        }
        return null;
    }

    public int getViewStableId(View view) {
        if (view == null) {
            return -1;
        }
        Integer numValueOf = (Integer) view.getTag(-876067254);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            view.setTag(-876067254, numValueOf);
        }
        return numValueOf.intValue();
    }
}
