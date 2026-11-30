package androidx.preference;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.r0;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class Preference implements Comparable<Preference> {
    private static final String CLIPBOARD_ID = "Preference";
    public static final int DEFAULT_ORDER = Integer.MAX_VALUE;
    private boolean mAllowDividerAbove;
    private boolean mAllowDividerBelow;
    private boolean mBaseMethodCalled;
    private final View.OnClickListener mClickListener;
    private final Context mContext;
    private boolean mCopyingEnabled;
    private Object mDefaultValue;
    private String mDependencyKey;
    private boolean mDependencyMet;
    private List<Preference> mDependents;
    private boolean mEnabled;
    private Bundle mExtras;
    private String mFragment;
    private boolean mHasId;
    private boolean mHasSingleLineTitleAttr;
    private Drawable mIcon;
    private int mIconResId;
    private boolean mIconSpaceReserved;
    private long mId;
    private Intent mIntent;
    private String mKey;
    private int mLayoutResId;
    private b mListener;
    private c mOnChangeListener;
    private d mOnClickListener;
    private e mOnCopyListener;
    private int mOrder;
    private boolean mParentDependencyMet;
    private PreferenceGroup mParentGroup;
    private boolean mPersistent;
    private androidx.preference.e mPreferenceDataStore;
    private j mPreferenceManager;
    private boolean mRequiresKey;
    private boolean mSelectable;
    private boolean mShouldDisableView;
    private boolean mSingleLineTitle;
    private CharSequence mSummary;
    private f mSummaryProvider;
    private CharSequence mTitle;
    private int mViewId;
    private boolean mVisible;
    private boolean mWasDetached;
    private int mWidgetLayoutResId;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new a();

        class a implements Parcelable.Creator<BaseSavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public BaseSavedState[] newArray(int i) {
                return new BaseSavedState[i];
            }
        }

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }

        public BaseSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.e0(view);
        }
    }

    interface b {
        void T(Preference preference);

        void n(Preference preference);

        void v(Preference preference);
    }

    public interface c {
        boolean a(Preference preference, Object obj);
    }

    public interface d {
        boolean a(Preference preference);
    }

    private static class e implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {
        private final Preference a;

        e(Preference preference) {
            this.a = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            CharSequence charSequenceC = this.a.C();
            if (!this.a.H() || TextUtils.isEmpty(charSequenceC)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceC);
            contextMenu.add(0, 0, 0, q.copy).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ClipboardManager clipboardManager = (ClipboardManager) this.a.j().getSystemService("clipboard");
            CharSequence charSequenceC = this.a.C();
            clipboardManager.setPrimaryClip(ClipData.newPlainText(Preference.CLIPBOARD_ID, charSequenceC));
            Toast.makeText(this.a.j(), this.a.j().getString(q.preference_copied, charSequenceC), 0).show();
            return true;
        }
    }

    public interface f<T extends Preference> {
        CharSequence a(T t);
    }

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mOrder = DEFAULT_ORDER;
        this.mViewId = 0;
        this.mEnabled = true;
        this.mSelectable = true;
        this.mPersistent = true;
        this.mDependencyMet = true;
        this.mParentDependencyMet = true;
        this.mVisible = true;
        this.mAllowDividerAbove = true;
        this.mAllowDividerBelow = true;
        this.mSingleLineTitle = true;
        this.mShouldDisableView = true;
        this.mLayoutResId = p.preference;
        this.mClickListener = new a();
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.Preference, i, i2);
        this.mIconResId = l4.l.l(typedArrayObtainStyledAttributes, s.Preference_icon, s.Preference_android_icon, 0);
        this.mKey = l4.l.m(typedArrayObtainStyledAttributes, s.Preference_key, s.Preference_android_key);
        this.mTitle = l4.l.n(typedArrayObtainStyledAttributes, s.Preference_title, s.Preference_android_title);
        this.mSummary = l4.l.n(typedArrayObtainStyledAttributes, s.Preference_summary, s.Preference_android_summary);
        this.mOrder = l4.l.d(typedArrayObtainStyledAttributes, s.Preference_order, s.Preference_android_order, DEFAULT_ORDER);
        this.mFragment = l4.l.m(typedArrayObtainStyledAttributes, s.Preference_fragment, s.Preference_android_fragment);
        this.mLayoutResId = l4.l.l(typedArrayObtainStyledAttributes, s.Preference_layout, s.Preference_android_layout, p.preference);
        this.mWidgetLayoutResId = l4.l.l(typedArrayObtainStyledAttributes, s.Preference_widgetLayout, s.Preference_android_widgetLayout, 0);
        this.mEnabled = l4.l.b(typedArrayObtainStyledAttributes, s.Preference_enabled, s.Preference_android_enabled, true);
        this.mSelectable = l4.l.b(typedArrayObtainStyledAttributes, s.Preference_selectable, s.Preference_android_selectable, true);
        this.mPersistent = l4.l.b(typedArrayObtainStyledAttributes, s.Preference_persistent, s.Preference_android_persistent, true);
        this.mDependencyKey = l4.l.m(typedArrayObtainStyledAttributes, s.Preference_dependency, s.Preference_android_dependency);
        int i3 = s.Preference_allowDividerAbove;
        this.mAllowDividerAbove = l4.l.b(typedArrayObtainStyledAttributes, i3, i3, this.mSelectable);
        int i4 = s.Preference_allowDividerBelow;
        this.mAllowDividerBelow = l4.l.b(typedArrayObtainStyledAttributes, i4, i4, this.mSelectable);
        if (typedArrayObtainStyledAttributes.hasValue(s.Preference_defaultValue)) {
            this.mDefaultValue = W(typedArrayObtainStyledAttributes, s.Preference_defaultValue);
        } else if (typedArrayObtainStyledAttributes.hasValue(s.Preference_android_defaultValue)) {
            this.mDefaultValue = W(typedArrayObtainStyledAttributes, s.Preference_android_defaultValue);
        }
        this.mShouldDisableView = l4.l.b(typedArrayObtainStyledAttributes, s.Preference_shouldDisableView, s.Preference_android_shouldDisableView, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(s.Preference_singleLineTitle);
        this.mHasSingleLineTitleAttr = zHasValue;
        if (zHasValue) {
            this.mSingleLineTitle = l4.l.b(typedArrayObtainStyledAttributes, s.Preference_singleLineTitle, s.Preference_android_singleLineTitle, true);
        }
        this.mIconSpaceReserved = l4.l.b(typedArrayObtainStyledAttributes, s.Preference_iconSpaceReserved, s.Preference_android_iconSpaceReserved, false);
        int i5 = s.Preference_isPreferenceVisible;
        this.mVisible = l4.l.b(typedArrayObtainStyledAttributes, i5, i5, true);
        int i10 = s.Preference_enableCopying;
        this.mCopyingEnabled = l4.l.b(typedArrayObtainStyledAttributes, i10, i10, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void H0(SharedPreferences.Editor editor) {
        if (this.mPreferenceManager.w()) {
            editor.apply();
        }
    }

    private void I0() {
        Preference preferenceI;
        String str = this.mDependencyKey;
        if (str == null || (preferenceI = i(str)) == null) {
            return;
        }
        preferenceI.J0(this);
    }

    private void J0(Preference preference) {
        List<Preference> list = this.mDependents;
        if (list != null) {
            list.remove(preference);
        }
    }

    private void h() {
        z();
        if (G0() && B().contains(this.mKey)) {
            c0(true, null);
            return;
        }
        Object obj = this.mDefaultValue;
        if (obj != null) {
            c0(false, obj);
        }
    }

    private void j0() {
        if (TextUtils.isEmpty(this.mDependencyKey)) {
            return;
        }
        Preference preferenceI = i(this.mDependencyKey);
        if (preferenceI != null) {
            preferenceI.k0(this);
            return;
        }
        throw new IllegalStateException("Dependency \"" + this.mDependencyKey + "\" not found for preference \"" + this.mKey + "\" (title: \"" + ((Object) this.mTitle) + "\"");
    }

    private void k0(Preference preference) {
        if (this.mDependents == null) {
            this.mDependents = new ArrayList();
        }
        this.mDependents.add(preference);
        preference.U(this, F0());
    }

    private void q0(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                q0(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public j A() {
        return this.mPreferenceManager;
    }

    public void A0(CharSequence charSequence) {
        if (D() != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.mSummary, charSequence)) {
            return;
        }
        this.mSummary = charSequence;
        M();
    }

    public SharedPreferences B() {
        if (this.mPreferenceManager == null) {
            return null;
        }
        z();
        return this.mPreferenceManager.l();
    }

    public final void B0(f fVar) {
        this.mSummaryProvider = fVar;
        M();
    }

    public CharSequence C() {
        return D() != null ? D().a(this) : this.mSummary;
    }

    public void C0(int i) {
        D0(this.mContext.getString(i));
    }

    public final f D() {
        return this.mSummaryProvider;
    }

    public void D0(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.mTitle)) {
            return;
        }
        this.mTitle = charSequence;
        M();
    }

    public CharSequence E() {
        return this.mTitle;
    }

    public final void E0(boolean z) {
        if (this.mVisible != z) {
            this.mVisible = z;
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.n(this);
            }
        }
    }

    public final int F() {
        return this.mWidgetLayoutResId;
    }

    public boolean F0() {
        return !I();
    }

    public boolean G() {
        return !TextUtils.isEmpty(this.mKey);
    }

    protected boolean G0() {
        return this.mPreferenceManager != null && J() && G();
    }

    public boolean H() {
        return this.mCopyingEnabled;
    }

    public boolean I() {
        return this.mEnabled && this.mDependencyMet && this.mParentDependencyMet;
    }

    public boolean J() {
        return this.mPersistent;
    }

    public boolean K() {
        return this.mSelectable;
    }

    public final boolean L() {
        return this.mVisible;
    }

    protected void M() {
        b bVar = this.mListener;
        if (bVar != null) {
            bVar.v(this);
        }
    }

    public void N(boolean z) {
        List<Preference> list = this.mDependents;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).U(this, z);
        }
    }

    protected void O() {
        b bVar = this.mListener;
        if (bVar != null) {
            bVar.T(this);
        }
    }

    public void P() {
        j0();
    }

    protected void Q(j jVar) {
        this.mPreferenceManager = jVar;
        if (!this.mHasId) {
            this.mId = jVar.f();
        }
        h();
    }

    protected void R(j jVar, long j) {
        this.mId = j;
        this.mHasId = true;
        try {
            Q(jVar);
        } finally {
            this.mHasId = false;
        }
    }

    public void S(l lVar) {
        Integer numValueOf;
        View view = lVar.itemView;
        view.setOnClickListener(this.mClickListener);
        view.setId(this.mViewId);
        TextView textView = (TextView) lVar.c(R.id.summary);
        if (textView != null) {
            CharSequence charSequenceC = C();
            if (TextUtils.isEmpty(charSequenceC)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceC);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) lVar.c(R.id.title);
        if (textView2 != null) {
            CharSequence charSequenceE = E();
            if (TextUtils.isEmpty(charSequenceE)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequenceE);
                textView2.setVisibility(0);
                if (this.mHasSingleLineTitleAttr) {
                    textView2.setSingleLine(this.mSingleLineTitle);
                }
                if (!K() && I() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) lVar.c(R.id.icon);
        if (imageView != null) {
            int i = this.mIconResId;
            if (i != 0 || this.mIcon != null) {
                if (this.mIcon == null) {
                    this.mIcon = j.a.b(this.mContext, i);
                }
                Drawable drawable = this.mIcon;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.mIcon != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.mIconSpaceReserved ? 4 : 8);
            }
        }
        View viewC = lVar.c(o.icon_frame);
        if (viewC == null) {
            viewC = lVar.c(R.id.icon_frame);
        }
        if (viewC != null) {
            if (this.mIcon != null) {
                viewC.setVisibility(0);
            } else {
                viewC.setVisibility(this.mIconSpaceReserved ? 4 : 8);
            }
        }
        if (this.mShouldDisableView) {
            q0(view, I());
        } else {
            q0(view, true);
        }
        boolean zK = K();
        view.setFocusable(zK);
        view.setClickable(zK);
        lVar.g(this.mAllowDividerAbove);
        lVar.h(this.mAllowDividerBelow);
        boolean zH = H();
        if (zH && this.mOnCopyListener == null) {
            this.mOnCopyListener = new e(this);
        }
        view.setOnCreateContextMenuListener(zH ? this.mOnCopyListener : null);
        view.setLongClickable(zH);
        if (!zH || zK) {
            return;
        }
        r0.r0(view, (Drawable) null);
    }

    protected void T() {
    }

    public void U(Preference preference, boolean z) {
        if (this.mDependencyMet == z) {
            this.mDependencyMet = !z;
            N(F0());
            M();
        }
    }

    public void V() {
        I0();
        this.mWasDetached = true;
    }

    protected Object W(TypedArray typedArray, int i) {
        return null;
    }

    @Deprecated
    public void X(y4.j jVar) {
    }

    public void Y(Preference preference, boolean z) {
        if (this.mParentDependencyMet == z) {
            this.mParentDependencyMet = !z;
            N(F0());
            M();
        }
    }

    protected void Z(Parcelable parcelable) {
        this.mBaseMethodCalled = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    void a(PreferenceGroup preferenceGroup) {
        if (preferenceGroup != null && this.mParentGroup != null) {
            throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
        }
        this.mParentGroup = preferenceGroup;
    }

    protected Parcelable a0() {
        this.mBaseMethodCalled = true;
        return AbsSavedState.EMPTY_STATE;
    }

    protected void b0(Object obj) {
    }

    public boolean c(Object obj) {
        c cVar = this.mOnChangeListener;
        return cVar == null || cVar.a(this, obj);
    }

    @Deprecated
    protected void c0(boolean z, Object obj) {
        b0(obj);
    }

    final void d() {
        this.mWasDetached = false;
    }

    public void d0() {
        j.c cVarH;
        if (I() && K()) {
            T();
            d dVar = this.mOnClickListener;
            if (dVar == null || !dVar.a(this)) {
                j jVarA = A();
                if ((jVarA == null || (cVarH = jVarA.h()) == null || !cVarH.F(this)) && this.mIntent != null) {
                    j().startActivity(this.mIntent);
                }
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i = this.mOrder;
        int i2 = preference.mOrder;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.mTitle;
        CharSequence charSequence2 = preference.mTitle;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.mTitle.toString());
    }

    protected void e0(View view) {
        d0();
    }

    void f(Bundle bundle) {
        Parcelable parcelable;
        if (!G() || (parcelable = bundle.getParcelable(this.mKey)) == null) {
            return;
        }
        this.mBaseMethodCalled = false;
        Z(parcelable);
        if (!this.mBaseMethodCalled) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    protected boolean f0(boolean z) {
        if (!G0()) {
            return false;
        }
        if (z == v(!z)) {
            return true;
        }
        z();
        SharedPreferences.Editor editorE = this.mPreferenceManager.e();
        editorE.putBoolean(this.mKey, z);
        H0(editorE);
        return true;
    }

    void g(Bundle bundle) {
        if (G()) {
            this.mBaseMethodCalled = false;
            Parcelable parcelableA0 = a0();
            if (!this.mBaseMethodCalled) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableA0 != null) {
                bundle.putParcelable(this.mKey, parcelableA0);
            }
        }
    }

    protected boolean g0(int i) {
        if (!G0()) {
            return false;
        }
        if (i == w(~i)) {
            return true;
        }
        z();
        SharedPreferences.Editor editorE = this.mPreferenceManager.e();
        editorE.putInt(this.mKey, i);
        H0(editorE);
        return true;
    }

    protected boolean h0(String str) {
        if (!G0()) {
            return false;
        }
        if (TextUtils.equals(str, x(null))) {
            return true;
        }
        z();
        SharedPreferences.Editor editorE = this.mPreferenceManager.e();
        editorE.putString(this.mKey, str);
        H0(editorE);
        return true;
    }

    protected <T extends Preference> T i(String str) {
        j jVar = this.mPreferenceManager;
        if (jVar == null) {
            return null;
        }
        return (T) jVar.a(str);
    }

    public boolean i0(Set<String> set) {
        if (!G0()) {
            return false;
        }
        if (set.equals(y(null))) {
            return true;
        }
        z();
        SharedPreferences.Editor editorE = this.mPreferenceManager.e();
        editorE.putStringSet(this.mKey, set);
        H0(editorE);
        return true;
    }

    public Context j() {
        return this.mContext;
    }

    public Bundle k() {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        return this.mExtras;
    }

    void l0() {
        if (TextUtils.isEmpty(this.mKey)) {
            throw new IllegalStateException("Preference does not have a key assigned.");
        }
        this.mRequiresKey = true;
    }

    public void m0(Bundle bundle) {
        f(bundle);
    }

    StringBuilder n() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequenceE = E();
        if (!TextUtils.isEmpty(charSequenceE)) {
            sb.append(charSequenceE);
            sb.append(' ');
        }
        CharSequence charSequenceC = C();
        if (!TextUtils.isEmpty(charSequenceC)) {
            sb.append(charSequenceC);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    public void n0(Bundle bundle) {
        g(bundle);
    }

    public String o() {
        return this.mFragment;
    }

    public void o0(Object obj) {
        this.mDefaultValue = obj;
    }

    long p() {
        return this.mId;
    }

    public void p0(boolean z) {
        if (this.mEnabled != z) {
            this.mEnabled = z;
            N(F0());
            M();
        }
    }

    public Intent q() {
        return this.mIntent;
    }

    public String r() {
        return this.mKey;
    }

    public void r0(int i) {
        s0(j.a.b(this.mContext, i));
        this.mIconResId = i;
    }

    public final int s() {
        return this.mLayoutResId;
    }

    public void s0(Drawable drawable) {
        if (this.mIcon != drawable) {
            this.mIcon = drawable;
            this.mIconResId = 0;
            M();
        }
    }

    public int t() {
        return this.mOrder;
    }

    public void t0(Intent intent) {
        this.mIntent = intent;
    }

    public String toString() {
        return n().toString();
    }

    public PreferenceGroup u() {
        return this.mParentGroup;
    }

    public void u0(String str) {
        this.mKey = str;
        if (!this.mRequiresKey || G()) {
            return;
        }
        l0();
    }

    protected boolean v(boolean z) {
        if (!G0()) {
            return z;
        }
        z();
        return this.mPreferenceManager.l().getBoolean(this.mKey, z);
    }

    public void v0(int i) {
        this.mLayoutResId = i;
    }

    protected int w(int i) {
        if (!G0()) {
            return i;
        }
        z();
        return this.mPreferenceManager.l().getInt(this.mKey, i);
    }

    final void w0(b bVar) {
        this.mListener = bVar;
    }

    protected String x(String str) {
        if (!G0()) {
            return str;
        }
        z();
        return this.mPreferenceManager.l().getString(this.mKey, str);
    }

    public void x0(c cVar) {
        this.mOnChangeListener = cVar;
    }

    public Set<String> y(Set<String> set) {
        if (!G0()) {
            return set;
        }
        z();
        return this.mPreferenceManager.l().getStringSet(this.mKey, set);
    }

    public void y0(d dVar) {
        this.mOnClickListener = dVar;
    }

    public androidx.preference.e z() {
        j jVar = this.mPreferenceManager;
        if (jVar != null) {
            jVar.j();
        }
        return null;
    }

    public void z0(int i) {
        if (i != this.mOrder) {
            this.mOrder = i;
            O();
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, l4.l.a(context, m.preferenceStyle, R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
