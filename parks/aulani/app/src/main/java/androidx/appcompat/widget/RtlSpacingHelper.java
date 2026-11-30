package androidx.appcompat.widget;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class RtlSpacingHelper {
    public static final int UNDEFINED = Integer.MIN_VALUE;
    private int mEnd;
    private int mExplicitLeft;
    private int mExplicitRight;
    private boolean mIsRelative;
    private boolean mIsRtl;
    private int mLeft;
    private int mRight;
    private int mStart;

    RtlSpacingHelper() {
        this.mLeft = 0;
        this.mRight = 0;
        this.mStart = Integer.MIN_VALUE;
        this.mEnd = Integer.MIN_VALUE;
        this.mExplicitLeft = 0;
        this.mExplicitRight = 0;
        this.mIsRtl = false;
        this.mIsRelative = false;
    }

    public int getLeft() {
        return this.mLeft;
    }

    public int getRight() {
        return this.mRight;
    }

    public int getStart() {
        if (this.mIsRtl == false) goto L7;
        return this.mRight;
    L7:
        return this.mLeft;
    }

    public int getEnd() {
        if (this.mIsRtl == false) goto L7;
        return this.mLeft;
    L7:
        return this.mRight;
    }

    public void setRelative(int r3, int r4) {
        this.mStart = r3;
        this.mEnd = r4;
        this.mIsRelative = true;
        if (this.mIsRtl == false) goto L9;
        if (r4 == Integer.MIN_VALUE) goto L6;
        this.mLeft = r4;
    L6:
        if (r3 == Integer.MIN_VALUE) goto L14;
        this.mRight = r3;
        return;
    L14:
        return;
    L9:
        if (r3 == Integer.MIN_VALUE) goto L11;
        this.mLeft = r3;
    L11:
        if (r4 == Integer.MIN_VALUE) goto L15;
        this.mRight = r4;
        return;
    }

    public void setAbsolute(int r2, int r3) {
        this.mIsRelative = false;
        if (r2 == Integer.MIN_VALUE) goto L5;
        this.mExplicitLeft = r2;
        this.mLeft = r2;
    L5:
        if (r3 == Integer.MIN_VALUE) goto L8;
        this.mExplicitRight = r3;
        this.mRight = r3;
        return;
    }

    public void setDirection(boolean r2) {
        if (r2 != this.mIsRtl) goto L5;
        return;
    L5:
        this.mIsRtl = r2;
        if (this.mIsRelative == true) goto L8;
        this.mLeft = this.mExplicitLeft;
        this.mRight = this.mExplicitRight;
        return;
    L8:
        if (r2 == false) goto L19;
        int r3 = this.mEnd;
        if (r3 != Integer.MIN_VALUE) goto L13;
        r3 = this.mExplicitLeft;
    L13:
        this.mLeft = r3;
        int r4 = this.mStart;
        if (r4 != Integer.MIN_VALUE) goto L17;
        r4 = this.mExplicitRight;
    L17:
        this.mRight = r4;
        return;
    L19:
        int r5 = this.mStart;
        if (r5 != Integer.MIN_VALUE) goto L23;
        r5 = this.mExplicitLeft;
    L23:
        this.mLeft = r5;
        int r6 = this.mEnd;
        if (r6 != Integer.MIN_VALUE) goto L27;
        r6 = this.mExplicitRight;
    L27:
        this.mRight = r6;
    }
}
