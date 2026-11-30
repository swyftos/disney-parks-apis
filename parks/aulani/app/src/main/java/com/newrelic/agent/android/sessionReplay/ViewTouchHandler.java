package com.newrelic.agent.android.sessionReplay;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.ComposeChecker;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ViewTouchHandler {
    private final SessionReplayConfiguration sessionReplayConfiguration;

    public ViewTouchHandler(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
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
                        boolean z = ((View) objFindViewAtCoords).getParent() instanceof ComposeView;
                    }
                    return objFindViewAtCoords;
                }
            }
        }
        return view;
    }

    public int getViewStableId(View view) {
        if (view == null) {
            return -1;
        }
        int iHashCode = "NewRelicSessionReplayViewId".hashCode();
        Integer numValueOf = (Integer) view.getTag(iHashCode);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            view.setTag(iHashCode, numValueOf);
        }
        return numValueOf.intValue();
    }

    public View getMaskedViewIfNeeded(View view, boolean z) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag();
        Object tag2 = view.getTag(R.id.newrelic_privacy);
        boolean z2 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag) || ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag2) || (view.getTag() != null && this.sessionReplayConfiguration.shouldUnmaskViewTag(view.getTag().toString())) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), view);
        boolean z3 = ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag) || ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag2) || (view.getTag() != null && this.sessionReplayConfiguration.shouldMaskViewTag(view.getTag().toString())) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), view);
        if ((!z || z2) && (z || !z3)) {
            return view;
        }
        return null;
    }

    private boolean isViewContainsPoint(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i >= i3 && i <= view.getWidth() + i3 && i2 >= i4 && i2 <= view.getHeight() + i4;
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, View view) {
        for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }
}
