package com.assaabloy.mobilekeys.api.internal.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final String[] a;
    private static char[] b;
    private static long c;
    private static int d;
    private static final String[] e;
    private static int f;
    private static int g;
    private static int j;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, int r8) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.util.e.$$a
            int r8 = r8 * 2
            int r1 = 1 - r8
            int r6 = 111 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L18
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r6 = r6 + r7
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.util.e.$$c(int, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        f = 1;
        d = 0;
        j = 1;
        c();
        Object[] objArr = new Object[1];
        h(24 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (52153 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 42 - (ViewConfiguration.getTouchSlop() >> 8), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        h(24 - (Process.myTid() >> 22), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 66, objArr2);
        String strIntern2 = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        h(ExpandableListView.getPackedPositionChild(0L) + 21, (char) (32348 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), 89 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr3);
        String strIntern3 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        h((ViewConfiguration.getScrollBarSize() >> 8) + 26, (char) ((Process.myTid() >> 22) + 48425), ImageFormat.getBitsPerPixel(0) + 110, objArr4);
        String strIntern4 = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        h(Color.argb(0, 0, 0, 0) + 30, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 135 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr5);
        String strIntern5 = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        h((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 26, (char) KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 165, objArr6);
        String strIntern6 = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        h(29 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (21404 - ExpandableListView.getPackedPositionGroup(0L)), 191 - View.resolveSize(0, 0), objArr7);
        String strIntern7 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        h(15 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 9887), 220 - (Process.myPid() >> 22), objArr8);
        String strIntern8 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        h(Drawable.resolveOpacity(0, 0) + 20, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 234, objArr9);
        String strIntern9 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        h(21 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (34646 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), Color.green(0) + ApduCommand.APDU_DATA_MAX_LENGTH, objArr10);
        String strIntern10 = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        h(14 - Color.red(0), (char) (678 - View.MeasureSpec.makeMeasureSpec(0, 0)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 277, objArr11);
        String strIntern11 = ((String) objArr11[0]).intern();
        Object[] objArr12 = new Object[1];
        h(27 - ExpandableListView.getPackedPositionGroup(0L), (char) (30798 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 290, objArr12);
        String strIntern12 = ((String) objArr12[0]).intern();
        Object[] objArr13 = new Object[1];
        h(24 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (ViewConfiguration.getTapTimeout() >> 16), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 316, objArr13);
        String strIntern13 = ((String) objArr13[0]).intern();
        Object[] objArr14 = new Object[1];
        h(KeyEvent.normalizeMetaState(0) + 23, (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 42949), 340 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr14);
        String strIntern14 = ((String) objArr14[0]).intern();
        Object[] objArr15 = new Object[1];
        h(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 27, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 45382), View.combineMeasuredStates(0, 0) + 363, objArr15);
        String strIntern15 = ((String) objArr15[0]).intern();
        Object[] objArr16 = new Object[1];
        h(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 36, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 390, objArr16);
        String strIntern16 = ((String) objArr16[0]).intern();
        Object[] objArr17 = new Object[1];
        h((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 26, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 425 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr17);
        String strIntern17 = ((String) objArr17[0]).intern();
        Object[] objArr18 = new Object[1];
        h(22 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (54298 - (ViewConfiguration.getEdgeSlop() >> 16)), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 452, objArr18);
        String strIntern18 = ((String) objArr18[0]).intern();
        Object[] objArr19 = new Object[1];
        h((Process.myPid() >> 22) + 29, (char) (49572 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)), 475 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr19);
        String strIntern19 = ((String) objArr19[0]).intern();
        Object[] objArr20 = new Object[1];
        h(53 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (49365 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), ((byte) KeyEvent.getModifierMetaStateMask()) + 504, objArr20);
        String strIntern20 = ((String) objArr20[0]).intern();
        Object[] objArr21 = new Object[1];
        h(52 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 555 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr21);
        String strIntern21 = ((String) objArr21[0]).intern();
        Object[] objArr22 = new Object[1];
        h(23 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), 607 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr22);
        String strIntern22 = ((String) objArr22[0]).intern();
        Object[] objArr23 = new Object[1];
        h(18 - (Process.myTid() >> 22), (char) (ViewConfiguration.getPressedStateDuration() >> 16), 630 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr23);
        String strIntern23 = ((String) objArr23[0]).intern();
        Object[] objArr24 = new Object[1];
        h((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 19, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (KeyEvent.getMaxKeyCode() >> 16) + 649, objArr24);
        String strIntern24 = ((String) objArr24[0]).intern();
        Object[] objArr25 = new Object[1];
        h(17 - (ViewConfiguration.getTouchSlop() >> 8), (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 670, objArr25);
        String strIntern25 = ((String) objArr25[0]).intern();
        Object[] objArr26 = new Object[1];
        h(17 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 62491), 686 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr26);
        String strIntern26 = ((String) objArr26[0]).intern();
        Object[] objArr27 = new Object[1];
        h(19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) View.resolveSize(0, 0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 703, objArr27);
        String strIntern27 = ((String) objArr27[0]).intern();
        Object[] objArr28 = new Object[1];
        h(View.combineMeasuredStates(0, 0) + 19, (char) ((-1) - ImageFormat.getBitsPerPixel(0)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 721, objArr28);
        String strIntern28 = ((String) objArr28[0]).intern();
        Object[] objArr29 = new Object[1];
        h(9 - View.resolveSize(0, 0), (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), Color.red(0) + 740, objArr29);
        String strIntern29 = ((String) objArr29[0]).intern();
        Object[] objArr30 = new Object[1];
        h(26 - View.MeasureSpec.getSize(0), (char) (Color.green(0) + 14179), 749 - (Process.myPid() >> 22), objArr30);
        String strIntern30 = ((String) objArr30[0]).intern();
        Object[] objArr31 = new Object[1];
        h(20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), 775 - View.resolveSizeAndState(0, 0, 0), objArr31);
        String strIntern31 = ((String) objArr31[0]).intern();
        Object[] objArr32 = new Object[1];
        h(Color.argb(0, 0, 0, 0) + 22, (char) (23787 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 795 - ((Process.getThreadPriority(0) + 20) >> 6), objArr32);
        String strIntern32 = ((String) objArr32[0]).intern();
        Object[] objArr33 = new Object[1];
        h((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 25, (char) (5884 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 817 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr33);
        String strIntern33 = ((String) objArr33[0]).intern();
        Object[] objArr34 = new Object[1];
        h(18 - ExpandableListView.getPackedPositionType(0L), (char) (View.MeasureSpec.getMode(0) + 47414), (KeyEvent.getMaxKeyCode() >> 16) + 842, objArr34);
        String strIntern34 = ((String) objArr34[0]).intern();
        Object[] objArr35 = new Object[1];
        h((ViewConfiguration.getWindowTouchSlop() >> 8) + 32, (char) (522 - Drawable.resolveOpacity(0, 0)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 860, objArr35);
        String strIntern35 = ((String) objArr35[0]).intern();
        Object[] objArr36 = new Object[1];
        h(28 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (View.resolveSizeAndState(0, 0, 0) + 27936), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 891, objArr36);
        String strIntern36 = ((String) objArr36[0]).intern();
        Object[] objArr37 = new Object[1];
        h(12 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (44398 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 919 - ExpandableListView.getPackedPositionChild(0L), objArr37);
        String strIntern37 = ((String) objArr37[0]).intern();
        Object[] objArr38 = new Object[1];
        h((KeyEvent.getMaxKeyCode() >> 16) + 16, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 49663), 931 - ExpandableListView.getPackedPositionChild(0L), objArr38);
        String strIntern38 = ((String) objArr38[0]).intern();
        Object[] objArr39 = new Object[1];
        h(AndroidCharacter.getMirror('0') - 27, (char) (5124 - Color.green(0)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 948, objArr39);
        String strIntern39 = ((String) objArr39[0]).intern();
        Object[] objArr40 = new Object[1];
        h(24 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (37146 - Color.green(0)), View.getDefaultSize(0, 0) + 969, objArr40);
        String strIntern40 = ((String) objArr40[0]).intern();
        Object[] objArr41 = new Object[1];
        h((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 24, (char) Color.argb(0, 0, 0, 0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 993, objArr41);
        String strIntern41 = ((String) objArr41[0]).intern();
        Object[] objArr42 = new Object[1];
        h(Color.alpha(0) + 28, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1017 - (Process.myPid() >> 22), objArr42);
        String strIntern42 = ((String) objArr42[0]).intern();
        Object[] objArr43 = new Object[1];
        h((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 32, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 60961), AndroidCharacter.getMirror('0') + 997, objArr43);
        String strIntern43 = ((String) objArr43[0]).intern();
        Object[] objArr44 = new Object[1];
        h(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1077 - KeyEvent.normalizeMetaState(0), objArr44);
        String strIntern44 = ((String) objArr44[0]).intern();
        Object[] objArr45 = new Object[1];
        h((ViewConfiguration.getDoubleTapTimeout() >> 16) + 23, (char) KeyEvent.normalizeMetaState(0), 1097 - KeyEvent.getDeadChar(0, 0), objArr45);
        String strIntern45 = ((String) objArr45[0]).intern();
        Object[] objArr46 = new Object[1];
        h((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 28, (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 30205), ExpandableListView.getPackedPositionGroup(0L) + 1120, objArr46);
        String strIntern46 = ((String) objArr46[0]).intern();
        Object[] objArr47 = new Object[1];
        h((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 27, (char) Drawable.resolveOpacity(0, 0), 1149 - (Process.myTid() >> 22), objArr47);
        String strIntern47 = ((String) objArr47[0]).intern();
        Object[] objArr48 = new Object[1];
        h(20 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ExpandableListView.getPackedPositionType(0L) + 61152), 1176 - View.combineMeasuredStates(0, 0), objArr48);
        e = new String[]{strIntern, strIntern2, strIntern3, strIntern4, strIntern5, strIntern6, strIntern7, strIntern8, strIntern9, strIntern10, strIntern11, strIntern12, strIntern13, strIntern14, strIntern15, strIntern16, strIntern17, strIntern18, strIntern19, strIntern20, strIntern21, strIntern22, strIntern23, strIntern24, strIntern25, strIntern26, strIntern27, strIntern28, strIntern29, strIntern30, strIntern31, strIntern32, strIntern33, strIntern34, strIntern35, strIntern36, strIntern37, strIntern38, strIntern39, strIntern40, strIntern41, strIntern42, strIntern43, strIntern44, strIntern45, strIntern46, strIntern47, ((String) objArr48[0]).intern()};
        Object[] objArr49 = new Object[1];
        h(6 - View.resolveSize(0, 0), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 1195 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr49);
        String strIntern48 = ((String) objArr49[0]).intern();
        Object[] objArr50 = new Object[1];
        h(12 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (Color.rgb(0, 0, 0) + 16801230), 1203 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr50);
        String strIntern49 = ((String) objArr50[0]).intern();
        Object[] objArr51 = new Object[1];
        h(KeyEvent.getDeadChar(0, 0) + 13, (char) (ExpandableListView.getPackedPositionGroup(0L) + 56879), (Process.myPid() >> 22) + 1214, objArr51);
        String strIntern50 = ((String) objArr51[0]).intern();
        Object[] objArr52 = new Object[1];
        h(View.combineMeasuredStates(0, 0) + 17, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1227, objArr52);
        String strIntern51 = ((String) objArr52[0]).intern();
        Object[] objArr53 = new Object[1];
        h(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 17, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 1244 - KeyEvent.normalizeMetaState(0), objArr53);
        String strIntern52 = ((String) objArr53[0]).intern();
        Object[] objArr54 = new Object[1];
        h(16 - KeyEvent.normalizeMetaState(0), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1260 - (KeyEvent.getMaxKeyCode() >> 16), objArr54);
        String strIntern53 = ((String) objArr54[0]).intern();
        Object[] objArr55 = new Object[1];
        h(Color.argb(0, 0, 0, 0) + 21, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 29281), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1276, objArr55);
        String strIntern54 = ((String) objArr55[0]).intern();
        Object[] objArr56 = new Object[1];
        h(11 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1298, objArr56);
        String strIntern55 = ((String) objArr56[0]).intern();
        Object[] objArr57 = new Object[1];
        h(7 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) (34268 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), ((Process.getThreadPriority(0) + 20) >> 6) + 1309, objArr57);
        String strIntern56 = ((String) objArr57[0]).intern();
        Object[] objArr58 = new Object[1];
        h(17 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (22063 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 1316 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr58);
        String strIntern57 = ((String) objArr58[0]).intern();
        Object[] objArr59 = new Object[1];
        h((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 25, (char) (Color.rgb(0, 0, 0) + 16777216), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1333, objArr59);
        String strIntern58 = ((String) objArr59[0]).intern();
        Object[] objArr60 = new Object[1];
        h(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 7, (char) (43776 - (ViewConfiguration.getPressedStateDuration() >> 16)), 1359 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr60);
        String strIntern59 = ((String) objArr60[0]).intern();
        Object[] objArr61 = new Object[1];
        h(Drawable.resolveOpacity(0, 0) + 6, (char) (55690 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 1366 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr61);
        String strIntern60 = ((String) objArr61[0]).intern();
        Object[] objArr62 = new Object[1];
        h(Color.red(0) + 5, (char) (17180 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), View.MeasureSpec.getSize(0) + 1372, objArr62);
        a = new String[]{strIntern48, strIntern49, strIntern50, strIntern51, strIntern52, strIntern53, strIntern54, strIntern55, strIntern56, strIntern57, strIntern58, strIntern59, strIntern60, ((String) objArr62[0]).intern()};
        g = (f + 125) % 128;
    }

    private static boolean a(Context context) {
        String[] strArr;
        int length;
        int i;
        boolean z;
        int i2 = j + 109;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            strArr = e;
            length = strArr.length;
            i = 1;
            z = false;
        } else {
            strArr = e;
            length = strArr.length;
            i = 0;
            z = false;
        }
        while (i < length) {
            try {
                context.getPackageManager().getPackageInfo(strArr[i], 0);
                d = (j + 55) % 128;
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            i++;
            j = (d + 39) % 128;
        }
        return z;
    }

    private static boolean b() throws Throwable {
        boolean z;
        String str = Build.TAGS;
        int i = j + 115;
        int i2 = i % 128;
        d = i2;
        if (i % 2 != 0) {
            if (str == null) {
                return true;
            }
            z = true;
        } else {
            if (str == null) {
                return false;
            }
            z = false;
        }
        j = (i2 + 45) % 128;
        Object[] objArr = new Object[1];
        h(ExpandableListView.getPackedPositionChild(0L) + 10, (char) Color.red(0), 8 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr);
        if (!str.contains(((String) objArr[0]).intern())) {
            return z;
        }
        int i3 = d + 61;
        j = i3 % 128;
        return i3 % 2 != 0;
    }

    static void c() {
        char[] cArr = new char[1377];
        ByteBuffer.wrap("ô°\u0089/ô®\u0089;\u000f\u0096\u008ca\u0002Ô\u0087Uô·\u0089?\u000f\u0082\u008c|\u0002\u008a\u0087U\u00050\u009b\u0095\u0018xôì\u0089)\u000f\u0088\u008c{\u0002Ó\u0087[\u00058\u009bÃ\u0018j\u009eÒ\u0013I\u0091\u007f\u0017¼\u0094s*í¯Q-!£\u009f r¦ý;E¹`?\u0084¼\f2ð?\u0019B\u008cÄ%G\u009fÉpLèÎ\u009fP=ÓÇU}ØïZ\u009cÜx_ÞáJdéæ\u0098h<ëÑmEð r\u0084ô)ô \u00895\u000f\u009c\u008c&\u0002Ó\u0087V\u0005<\u009b\u009e\u0018o\u009eÒ\u0013X\u0091\"\u0017\u009b\u0094\u007f*³¯G-&£\u009a d¦ê;B¹=?\u0080¼\u000e\u008aú÷sq\u0083ò7|\u0093ù\u0003{`åÞf1à\u0097m\u0017ïii\u009dê)T´Ñ\u0018SjÝÄ^.Ø±I\u00894\u001c²µ1\u000f¿å:x¸\t&¶¥J#â®{,\u001dª³)[\u0097À\u0012|\u0090T\u001e°\u009d]\u001bÁ\u0086{\u0004\u0015\u0082¹\u0001&\u008f×\niô \u00895\u000f\u009c\u008c&\u0002Ý\u0087_\u00056\u009b\u0084\u0018x\u009eÒ\u0013V\u0091>\u0017\u0088\u0094(*é¯Q->£\u009a s¦÷;X¹:?\u0097¼\u00192ö·]5?Ë\u0085H\u0015Îôô \u00895\u000f\u009c\u008c&\u0002Õ\u0087_\u00058\u009b\u0088\u0018y\u009eÍ\u0013P\u00914\u0017Á\u0094g*í¯D-\"£\u009f `¦ê;V¹ ?\u0091¼\u00152õ·W§<Ú©\\\u0000ßºQUÔÍVºÈ\u0018KâÍX@ÊÂ¹D]ÇûyoüÌ~½ð\u0019sôõ`h\u0085ê¡l\fïÎabäÂf¼\u0098\b\u001b\u0086Ò?¯ª)\u0003ª¹$A¡Ä#¦½\u001f>û¸J5Ã·¼1^²ê\fwô \u00895\u000f\u009c\u008c&\u0002Ó\u0087Q\u0005%\u009b\u0086\u0018d\u009eÊ\u0013W\u0091'\u0017\u009a\u0094(*ð¯U-4£\u0083 r¦ósö\u000ec\u0088Ê\u000bp\u0085\u009a\u0000\u0001\u0082m\u001cÝ\u009f/\u0019\u009b\u0094\u0000\u0016r\u0090\u0097\u0013;\u00ad¢(\fªb$É§$!«¼\u0013ö\u0006\u008b\u0093\r:\u008e\u0080\u0000j\u0085ñ\u0007\u009d\u0099-\u001aÂ\u009c*\u0011í\u0093\u0099\u0015&\u0096Ô\u008cîñ{wÒôhz\u009aÿ\u001d}~ãÆ`,æ\u008dk\u001béwoÏì#Rý×\u0015UsÛÁX,ÞºC\u0010ÁcGÀÄ@JºÏ\u0013Msô \u00895\u000f\u009c\u008c&\u0002Ý\u0087V\u0005<\u009b\u009d\u0018~\u009eÒ\u0013R\u0091~\u0017\u009d\u0094i*ò¯@-}£\u008d m¦÷;U¹/?\u0089Se.ð¨Y+ã¥\u0003 \u0097¢õ<Y¿¦9\u001d´\u009d6ü°D3í\u008d>\b\u0083\u008a÷\u0004B\u0087¥\u0001/\u009c\u009d\u001eä\u0098TEæ8s¾Ú=`³\u008a6\u0017´f*Ù©%/\u008d¢\u0014 r¦Ü%4\u009b¯\u001e\u0013\u009c;\u0012Þ\u0091(\u0017³\u008a\u001c\bi\u008eÍ\r[\u0083º\u0006\u0011\u0084}ô \u00895\u000f\u009c\u008c&\u0002Ì\u0087Q\u0005 \u009b\u009f\u0018c\u009eË\u0013R\u00914\u0017\u009a\u0094r*é¯U-}£\u0098 n¦õ;Z¹/?\u008b¼\u001d2ü·W5;ËÎH\u0013ÎÿCNÁ!G\u008dÄ\tZôô \u00895\u000f\u009c\u008c&\u0002Ã\u0087W\u00058\u009b\u0083\u0018e\u009eÔ\u0013P\u00914\u0017\u008a\u0094i*³¯X-&£\u0089 j¦á;G¹/?\u0091¼\u001f2ó·W5; º]/Û\u0086X<ÖÞSLÑ*O\u009aÌaJÍÇPEdÃ\u0099@}þä{Eù0w\u0080ôzröïNm<5\u0004H\u0091Î8M\u0082ÃqFûÄ\u009cZ,ÙÝ_iÒôP\u0090ÖeUÃëInàì\u0086b;áÄgNúòx\u0084þ5}±óQvóô\u009d\n6\u0089´4uIàÏILóÂ\u0013G\u0085Åä[KØ±^\u001eÓ\u0088Q«×LT¶ê&o\u0085íïcQà³fcû\u0080yòÿ\\|Åò'w\u0089õû\u000b\u001b\u0088ã\u000e-\u0083¹\u0001á\u0087F\u0004í\u009a-\u001f\u0091\u009dþ\u0013b\u0090Î\u0016>«\u00ad)ò¯~,Ó¢3'\u0090¥\r;/¸å>\u0010³½1#ô \u00895\u000f\u009c\u008c&\u0002Æ\u0087P\u00051\u009b\u009e\u0018d\u009eË\u0013]\u0091~\u0017\u0099\u0094c*ó¯P-:£\u0084 f¦¶;U¹'?\u0089¼\u00102ò·\\5.ËÎH6ÎøClÁ4G\u0093Ä8ZøßD]+Ó·P\u001bÖëkxé'o«ì\u0006bæçEeØûúx?þßsbñóô \u00895\u000f\u009c\u008c&\u0002Ä\u0087V\u00050\u009b\u0080\u0018{\u009e×\u0013J\u0091~\u0017\u0083\u0094s*þ¯_-*£\u009a `¦ì;T¹&?\u0080¼\u000eô \u00895\u000f\u009c\u008c&\u0002Å\u0087R\u00054\u009b\u008f\u0018`\u009eÏ\u0013X\u0091\"\u0017\u009b\u0094g*ñ¯D-;£\u008bô¬\u0089(\u000f\u0096\u008c&\u0002Å\u0087R\u00054\u009b\u008f\u0018`\u009eÏ\u0013X\u0091\"\u0017\u009b\u0094(*ð¯U-!£\u0081 d¦ìô \u00895\u000f\u009c\u008c&\u0002Æ\u0087R\u00059\u009b\u0085\u0018e\u009eÍ\u0013W\u00915\u0017Á\u0094`*ï¯Q-6\u0000»}.û\u0087x=öÎs@ñ>o\u0098ìtjËçMe\"ã\u0090`3Þç[_Ù8ô¬\u0089(\u000f\u0096\u008c&\u0002Ä\u0087L\u00050\u009b\u0089\u0018{\u009eÎ\u0013X\u0091)\u0017\u009c\u0094(*õ¯U-0£\u0081ô \u00895\u000f\u009c\u008c&\u0002Å\u0087_\u0005&\u009b\u0089\u0018j\u009eÒ\u0013I\u00916\u0017\u009a\u0094j*ñ¯\u001a-5£\u009d eô \u00895\u000f\u009c\u008c&\u0002Ý\u0087S\u00054\u009b\u009c\u0018{ÃÃ¾V8ÿ»E5 °+2\u0018¬â/\t©³$1¦V ø£\b\u001d\u0091\u00983\u001a\u001e\u0094à\u0017\f\u0091\u0088\f \u008eL\bê\u008bs\u0005\u009d\u0080#ô¬\u0089(\u000f\u0096\u008c&\u0002Ê\u0087Q\u00057\u009b\u0085\u0018g\u009eË\u0013J\u0091=\u0017Á\u0094g*ó¯P-!£\u0085 h¦ü¨KÕÞSwÐÍ^-Û»YÚÇuD\u008fÂ O¶Í\u0095KsÈ\u009dvXó±qÝÿu|Äú\u001fg³åÂâ\\\u009fÉ\u0019`\u009aÚ\u0014:\u0091¬\u0013Í\u008db\u000e\u0098\u00887\u0005¡\u0087\u0082\u0001p\u0082\u009b<\f¹\u00ad;Ýµw6Ó°\u0011-»¯Ö)xªô$\u0002M\u00960\u000f¶é5S»ð>l¼\b\"³¡I'ñª!(\u0000®«-U\u0093Î\u0016f\u0094\n\u001a±öª\u008b?\r\u0096\u008e,\u0000Þ\u0085[\u00073\u0099\u0089\u001ai\u009cÛ\u0011F\u0093t\u0015\u0084\u0096b(ó\u00adL/6¡\u0089\"o¤¼9X» =\u0097¾\u00060¿µU7\"É\u0084J\u0014ÌûABÃ<\u0099\u008cä\bb¶á\u0006oêê{h\u001aö»uHóã~mü^zªùBGÅÂd@\u001cÎ¹MDËÜV9Ô\u0003R¤Ñ2_ÚÚuX\f¦²YÏ$Z¢ó!I¯°*<¨U6çµ\u00033¬¾;<Z6 K5Í\u009cN&ÀÄEWÇ=YÂÚl\\ÃÑTS5Õ°Veèôm\\à¤\u009d1\u001b\u0098\u0098\"\u0016À\u0093R\u00110\u008f\u009a\fc\u008aÃ\u0007N\u0085z\u0003\u0087\u0080r>ö»A96·\u009d4`²î/Geº\u0018!\u009e\u009f\u001dq\u0093Õ\u0016{\u0094a\n\u009b\u0089t\u000fç\u0082\r\u0000#\u0086\u0093\u0005C»©>W¼&2\u0085±D7¬ªN(5®\u0091-9ô \u00895\u000f\u009c\u008c&\u0002Ã\u0087[\u0005#\u009b\u008d\u0018o\u009eÔ\u0013X\u0091>\u0017\u008c\u0094c*³¯F-<£\u0085 u¦û;[¹!?\u0084¼\u0017ô \u00895\u000f\u009c\u008c&\u0002Ã\u0087[\u0005#\u009b\u008d\u0018o\u009eÔ\u0013X\u0091>\u0017\u008c\u0094c*³¯F-<£\u0085 u¦û;[¹!?\u0084¼\u00172ë·^5<Ë\u0093\u001a\u0086g\u001eáþb[ìéi}ë\u0002uãöKpíý|\u007f\u0003ù¡zNÄØA;Ã\nM»ÎOHÊÕsW\u000bÑêR4ÜÔY`Û\u001c% ¦2 Û\u00adi/\u0017ô \u00895\u000f\u009c\u008c&\u0002Ô\u0087_\u0005 \u009b\u009e\u0018b\u009eÉ\u0013\u0017\u0091#\u0017\u009a\u0094d*î¯@-!£\u008b u¦ýô \u00895\u000f\u009c\u008c&\u0002Æ\u0087S\u0005%\u009b\u0084\u0018d\u009eÐ\u0013X\u0091#\u0017Á\u0094n*ô¯P-6£\u0087 x¦ê;X¹!?\u0091\u0081]üÈzaùÛw;ò®pØîym\u0099ë-f¥äÞb<á\u0093_\tÚ\u00adXËÖzU\u0085Ó\u0017N¥ÌÜJlÉàG\u0002Â©@Æ¾x=çô \u00895\u000f\u009c\u008c&\u0002Á\u0087Q\u0005'\u009b\u0081\u0018r\u009eÊ\u0013T\u0091~\u0017\u0087\u0094o*ù¯Q-!£\u0085 n¦ì;g¹<?\u0080¼\u00112ò·G5$\u001a@gÕá|bÆì!i±ëÇuaö\u0092p*ý´\u007f\u009eùgz\u008fÄ\u0019A±ÃÁMeÎ\u008eH\fôì\u0089)\u000f\u0093\u008ca\u0002É\u0087\u0011©\"ÔçRFÑµ_\u001dÚ\u0095XöÆ\rE§Ã\u0005N\u0099Ì±*ÃW\u0006Ñ§RTÜüYtÛ\u0017EìÆ\\@ïÍ\u007fO\u0011Éïôì\u0089>\u000f\u0090\u008c|\u0002Æ\u0087\u0011\u00059\u009b\u0083\u0018h\u009eÃ\u0013U\u0091\u007f\u0017\u0097\u0094d*ô¯Z-|ôì\u0089>\u000f\u0090\u008c|\u0002Æ\u0087\u0011\u00059\u009b\u0083\u0018h\u009eÃ\u0013U\u0091\u007f\u0017\u008d\u0094o*ó¯\u001bôì\u0089)\u000f\u0088\u008c{\u0002Ó\u0087[\u00058\u009bÃ\u0018x\u009eÆ\u0013\u0016\u0091(\u0017\u008d\u0094o*ó¯\u001b\u0086\u008cûI}èþ\u001bp³õ;wXé£j\tì«a7ã\u001feéæ\u0007X\u0094Ý8_@ÑëR\u0007Ô\u009dIxôì\u0089>\u000f\u0090\u008c|\u0002Æ\u0087\u0011\u00059\u009b\u0083\u0018h\u009eÃ\u0013U\u0091\u007fq0\fõ\u008aX\tû\u0087\u0019\u0002\u008b\u0080ç\u001e\u001f¢Ãß\u0006Y§ÚTTüÑtS\u0017ÍìNFÈäExÇPAîÂL|Êùo{Sôì\u0089)\u000f\u0088\u008c{\u0002Ó\u0087[\u00058\u009bÃ\u0018~\u009eÑ\u0013K\u0091\u007f\u0017\u0098\u0094c*°¯Z-6£\u008f e¦µ;E¹!?\u008a¼\b2´_ì\"9¤\u0090'k©Ï,[®z-fP´Ö\u001aUöÛL^\u009b·ñÊ#L\u0089ÏcA\u0095".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1377);
        b = cArr;
        c = 3463643025877207386L;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a7 A[RETURN] */
    public static final boolean e(Context context) throws Throwable {
        Object[] objArr;
        int i = d + 3;
        j = i % 128;
        if (i % 2 == 0) {
            b();
            throw null;
        }
        if (!b() && !e() && !a(context)) {
            int i2 = d + 83;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr2 = new Object[1];
                h(3 << (ViewConfiguration.getMaximumFlingVelocity() + 20), (char) Drawable.resolveOpacity(1, 1), (-1) / TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, 'X'), objArr2);
                if (!e(((String) objArr2[0]).intern())) {
                    objArr = new Object[1];
                    h(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 7, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 2 - Color.alpha(0), objArr);
                    if (e(((String) objArr[0]).intern())) {
                        return false;
                    }
                }
            } else {
                Object[] objArr3 = new Object[1];
                h((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2, (char) Drawable.resolveOpacity(0, 0), (-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr3);
                if (!e(((String) objArr3[0]).intern())) {
                    objArr = new Object[1];
                    h(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 7, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 2 - Color.alpha(0), objArr);
                    if (e(((String) objArr[0]).intern())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c6  */
    private static void h(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i];
        oVar.a = 0;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            $11 = ($10 + 81) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(b[i2 + i4])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                    int i5 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 18;
                    i3 = -171558535;
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b2 = (byte) ($$b & 3);
                    byte b3 = (byte) (b2 - 1);
                    c3 = 1;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, i5, touchSlop, 1794125508, false, $$c(b2, b3, b3), new Class[]{cls});
                } else {
                    i3 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i4;
                long j3 = c;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c3] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 2099;
                    int maxKeyCode = 19 - (KeyEvent.getMaxKeyCode() >> 16);
                    char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 60986);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    String str$$c = $$c(b4, b5, b5);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, maxKeyCode, threadPriority, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2387 - (SystemClock.elapsedRealtime() > r6 ? 1 : (SystemClock.elapsedRealtime() == r6 ? 0 : -1)), 18 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), (char) (AndroidCharacter.getMirror('0') + 4631), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            int i11 = $10 + 93;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 2386, 17 - View.MeasureSpec.getMode(0), (char) (4679 - (ViewConfiguration.getWindowTouchSlop() >> 8)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                int i12 = 62 / 0;
            } else {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2387 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 17 - View.resolveSize(0, 0), (char) (KeyEvent.getDeadChar(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{114, 93, -12, 44};
        $$b = 205;
    }

    private static boolean e(String str) {
        boolean z;
        String[] strArr = a;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            String str2 = strArr[i];
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(str);
            if (new File(sb.toString()).exists()) {
                z = true;
                break;
            }
            i++;
            d = (j + 87) % 128;
        }
        int i2 = d + 93;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return z;
    }

    private static boolean e() throws Throwable {
        boolean z = false;
        try {
            Object[] objArr = new Object[1];
            h((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 25, (char) (ViewConfiguration.getPressedStateDuration() >> 16), Color.green(0) + 17, objArr);
            if (new File(((String) objArr[0]).intern()).exists()) {
                d = (j + 63) % 128;
                z = true;
            }
            j = (d + 51) % 128;
        } catch (Exception unused) {
        }
        return z;
    }
}
