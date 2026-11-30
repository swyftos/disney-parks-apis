package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.q0;
import androidx.customview.view.AbsSavedState;
import com.baidu.location.BDLocation;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    static final o f1658a0 = null;
    private boolean A;
    y4.a B;
    private boolean C;
    private CharSequence D;
    private boolean E;
    private boolean F;
    private int G;
    private boolean H;
    private CharSequence I;
    private CharSequence J;
    private boolean K;
    private int L;
    SearchableInfo M;
    private Bundle N;
    private final Runnable O;
    private Runnable P;
    private final WeakHashMap<String, Drawable.ConstantState> Q;
    private final View.OnClickListener R;
    View.OnKeyListener S;
    private final TextView.OnEditorActionListener T;
    private final AdapterView.OnItemClickListener U;
    private final AdapterView.OnItemSelectedListener V;
    private TextWatcher W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SearchAutoComplete f1659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f1660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f1661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f1662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ImageView f1663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ImageView f1664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ImageView f1665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final ImageView f1666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f1667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p f1668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f1669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Rect f1670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f1671m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f1672n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ImageView f1673o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Drawable f1674p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f1675q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f1676r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Intent f1677s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Intent f1678t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CharSequence f1679u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private m f1680v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private l f1681w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View.OnFocusChangeListener f1682x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f1683y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1684z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1685c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1685c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeValue(Boolean.valueOf(this.f1685c));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1685c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1686e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SearchView f1687f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1688g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Runnable f1689h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, i.a.f16777p);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i6 = configuration.screenWidthDp;
            int i7 = configuration.screenHeightDp;
            if (i6 >= 960 && i7 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i6 >= 600) {
                return 192;
            }
            if (i6 < 640 || i7 < 480) {
                return BDLocation.TypeCoarseLocation;
            }
            return 192;
        }

        void b() {
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f1688g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1688g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1686e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1688g) {
                removeCallbacks(this.f1689h);
                post(this.f1689h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z6, int i6, Rect rect) {
            super.onFocusChanged(z6, i6, rect);
            this.f1687f.F();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
            if (i6 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1687f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i6, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z6) {
            super.onWindowFocusChanged(z6);
            if (z6 && this.f1687f.hasFocus() && getVisibility() == 0) {
                this.f1688g = true;
                if (SearchView.s(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z6) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z6) {
                this.f1688g = false;
                removeCallbacks(this.f1689h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1688g = true;
                    return;
                }
                this.f1688g = false;
                removeCallbacks(this.f1689h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f1687f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i6) {
            super.setThreshold(i6);
            this.f1686e = i6;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i6) {
            super(context, attributeSet, i6);
            this.f1689h = new a();
            this.f1686e = getThreshold();
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            SearchView.this.E(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.L();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y4.a aVar = SearchView.this.B;
            if (aVar instanceof b0) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z6) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1682x;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z6);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            SearchView.this.h();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1663e) {
                searchView.B();
                return;
            }
            if (view == searchView.f1665g) {
                searchView.x();
                return;
            }
            if (view == searchView.f1664f) {
                searchView.C();
            } else if (view == searchView.f1666h) {
                searchView.G();
            } else if (view == searchView.f1659a) {
                searchView.n();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i6, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.M == null) {
                return false;
            }
            if (searchView.f1659a.isPopupShowing() && SearchView.this.f1659a.getListSelection() != -1) {
                return SearchView.this.D(view, i6, keyEvent);
            }
            if (SearchView.this.f1659a.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i6 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.v(0, null, searchView2.f1659a.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
            SearchView.this.C();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            SearchView.this.y(i6, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
            SearchView.this.z(i6);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i6) {
            searchAutoComplete.setInputMethodMode(i6);
        }
    }

    public interface l {
        boolean a();
    }

    public interface m {
        boolean a(String str);

        boolean b(String str);
    }

    public interface n {
    }

    private static class o {
    }

    private static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f1701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f1702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f1703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f1704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f1705e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1706f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1705e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1702b = new Rect();
            this.f1704d = new Rect();
            this.f1703c = new Rect();
            a(rect, rect2);
            this.f1701a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1702b.set(rect);
            this.f1704d.set(rect);
            Rect rect3 = this.f1704d;
            int i6 = this.f1705e;
            rect3.inset(-i6, -i6);
            this.f1703c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z6;
            boolean z7;
            int x6 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z8 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z7 = this.f1706f;
                    if (z7 && !this.f1704d.contains(x6, y6)) {
                        z8 = z7;
                        z6 = false;
                    }
                } else if (action != 3) {
                    z6 = true;
                    z8 = false;
                } else {
                    z7 = this.f1706f;
                    this.f1706f = false;
                }
                z8 = z7;
                z6 = true;
            } else if (this.f1702b.contains(x6, y6)) {
                this.f1706f = true;
                z6 = true;
            } else {
                z6 = true;
                z8 = false;
            }
            if (!z8) {
                return false;
            }
            if (!z6 || this.f1703c.contains(x6, y6)) {
                Rect rect = this.f1703c;
                motionEvent.setLocation(x6 - rect.left, y6 - rect.top);
            } else {
                motionEvent.setLocation(this.f1701a.getWidth() / 2, this.f1701a.getHeight() / 2);
            }
            return this.f1701a.dispatchTouchEvent(motionEvent);
        }
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.L);
    }

    private void H() {
        post(this.O);
    }

    private void I(int i6) {
        Editable text = this.f1659a.getText();
        Cursor cursorB = this.B.b();
        if (cursorB == null) {
            return;
        }
        if (!cursorB.moveToPosition(i6)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.B.convertToString(cursorB);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    private void K() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f1659a.getText());
        this.f1665g.setVisibility(!zIsEmpty || (this.f1684z && !this.K) ? 0 : 8);
        Drawable drawable = this.f1665g.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void M() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1659a;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(p(queryHint));
    }

    private void N() {
        this.f1659a.setThreshold(this.M.getSuggestThreshold());
        this.f1659a.setImeOptions(this.M.getImeOptions());
        int inputType = this.M.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.M.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f1659a.setInputType(inputType);
        y4.a aVar = this.B;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.M.getSuggestAuthority() != null) {
            b0 b0Var = new b0(getContext(), this, this.M, this.Q);
            this.B = b0Var;
            this.f1659a.setAdapter(b0Var);
            ((b0) this.B).w(this.E ? 2 : 1);
        }
    }

    private void O() {
        this.f1662d.setVisibility((t() && (this.f1664f.getVisibility() == 0 || this.f1666h.getVisibility() == 0)) ? 0 : 8);
    }

    private void P(boolean z6) {
        this.f1664f.setVisibility((this.C && t() && hasFocus() && (z6 || !this.H)) ? 0 : 8);
    }

    private void Q(boolean z6) {
        this.A = z6;
        int i6 = 8;
        int i7 = z6 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f1659a.getText());
        this.f1663e.setVisibility(i7);
        P(!zIsEmpty);
        this.f1660b.setVisibility(z6 ? 8 : 0);
        if (this.f1673o.getDrawable() != null && !this.f1684z) {
            i6 = 0;
        }
        this.f1673o.setVisibility(i6);
        K();
        R(zIsEmpty);
        O();
    }

    private void R(boolean z6) {
        int i6 = 8;
        if (this.H && !r() && z6) {
            this.f1664f.setVisibility(8);
            i6 = 0;
        }
        this.f1666h.setVisibility(i6);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(i.d.f16803g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(i.d.f16804h);
    }

    private Intent i(String str, Uri uri, String str2, String str3, int i6, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.J);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.N;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i6 != 0) {
            intent.putExtra("action_key", i6);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.M.getSearchActivity());
        return intent;
    }

    private Intent j(Cursor cursor, int i6, String str) {
        String strN;
        try {
            try {
                String strN2 = b0.n(cursor, "suggest_intent_action");
                if (strN2 == null) {
                    strN2 = this.M.getSuggestIntentAction();
                }
                if (strN2 == null) {
                    strN2 = "android.intent.action.SEARCH";
                }
                String str2 = strN2;
                String strN3 = b0.n(cursor, "suggest_intent_data");
                if (strN3 == null) {
                    strN3 = this.M.getSuggestIntentData();
                }
                if (strN3 != null && (strN = b0.n(cursor, "suggest_intent_data_id")) != null) {
                    strN3 = strN3 + "/" + Uri.encode(strN);
                }
                return i(str2, strN3 == null ? null : Uri.parse(strN3), b0.n(cursor, "suggest_intent_extra_data"), b0.n(cursor, "suggest_intent_query"), i6, str);
            } catch (RuntimeException unused) {
                cursor.getPosition();
                return null;
            }
        } catch (RuntimeException unused2) {
            return null;
        }
    }

    private Intent k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.N;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent l(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void m() {
        this.f1659a.dismissDropDown();
    }

    private void o(View view, Rect rect) {
        view.getLocationInWindow(this.f1671m);
        getLocationInWindow(this.f1672n);
        int[] iArr = this.f1671m;
        int i6 = iArr[1];
        int[] iArr2 = this.f1672n;
        int i7 = i6 - iArr2[1];
        int i8 = iArr[0] - iArr2[0];
        rect.set(i8, i7, view.getWidth() + i8, view.getHeight() + i7);
    }

    private CharSequence p(CharSequence charSequence) {
        if (!this.f1684z || this.f1674p == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f1659a.getTextSize()) * 1.25d);
        this.f1674p.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1674p), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean q() {
        Intent intent;
        SearchableInfo searchableInfo = this.M;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.M.getVoiceSearchLaunchWebSearch()) {
                intent = this.f1677s;
            } else {
                intent = this.M.getVoiceSearchLaunchRecognizer() ? this.f1678t : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean s(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private void setQuery(CharSequence charSequence) {
        this.f1659a.setText(charSequence);
        this.f1659a.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    private boolean t() {
        return (this.C || this.H) && !r();
    }

    private void u(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException unused) {
            intent.toString();
        }
    }

    private boolean w(int i6, int i7, String str) {
        Cursor cursorB = this.B.b();
        if (cursorB == null || !cursorB.moveToPosition(i6)) {
            return false;
        }
        u(j(cursorB, i7, str));
        return true;
    }

    protected void A(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void B() {
        Q(false);
        this.f1659a.requestFocus();
        this.f1659a.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1683y;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void C() {
        Editable text = this.f1659a.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f1680v;
        if (mVar == null || !mVar.b(text.toString())) {
            if (this.M != null) {
                v(0, null, text.toString());
            }
            this.f1659a.setImeVisibility(false);
            m();
        }
    }

    boolean D(View view, int i6, KeyEvent keyEvent) {
        if (this.M != null && this.B != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i6 == 66 || i6 == 84 || i6 == 61) {
                return y(this.f1659a.getListSelection(), 0, null);
            }
            if (i6 == 21 || i6 == 22) {
                this.f1659a.setSelection(i6 == 21 ? 0 : this.f1659a.length());
                this.f1659a.setListSelection(0);
                this.f1659a.clearListSelection();
                this.f1659a.b();
                return true;
            }
            if (i6 == 19) {
                this.f1659a.getListSelection();
                return false;
            }
        }
        return false;
    }

    void E(CharSequence charSequence) {
        Editable text = this.f1659a.getText();
        this.J = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        P(!zIsEmpty);
        R(zIsEmpty);
        K();
        O();
        if (this.f1680v != null && !TextUtils.equals(charSequence, this.I)) {
            this.f1680v.a(charSequence.toString());
        }
        this.I = charSequence.toString();
    }

    void F() {
        Q(r());
        H();
        if (this.f1659a.hasFocus()) {
            n();
        }
    }

    void G() {
        SearchableInfo searchableInfo = this.M;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(l(this.f1677s, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(k(this.f1678t, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    public void J(CharSequence charSequence, boolean z6) {
        this.f1659a.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1659a;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.J = charSequence;
        }
        if (!z6 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        C();
    }

    void L() {
        int[] iArr = this.f1659a.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1661c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1662d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.F = true;
        super.clearFocus();
        this.f1659a.clearFocus();
        this.f1659a.setImeVisibility(false);
        this.F = false;
    }

    public int getImeOptions() {
        return this.f1659a.getImeOptions();
    }

    public int getInputType() {
        return this.f1659a.getInputType();
    }

    public int getMaxWidth() {
        return this.G;
    }

    public CharSequence getQuery() {
        return this.f1659a.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.D;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.M;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1679u : getContext().getText(this.M.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f1676r;
    }

    int getSuggestionRowLayout() {
        return this.f1675q;
    }

    public y4.a getSuggestionsAdapter() {
        return this.B;
    }

    void h() {
        if (this.f1667i.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1661c.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = o0.b(this);
            int dimensionPixelSize = this.f1684z ? resources.getDimensionPixelSize(i.d.f16801e) + resources.getDimensionPixelSize(i.d.f16802f) : 0;
            this.f1659a.getDropDownBackground().getPadding(rect);
            this.f1659a.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f1659a.setDropDownWidth((((this.f1667i.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void n() {
        k.a(this.f1659a);
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewCollapsed() {
        J("", false);
        clearFocus();
        Q(true);
        this.f1659a.setImeOptions(this.L);
        this.K = false;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewExpanded() {
        if (this.K) {
            return;
        }
        this.K = true;
        int imeOptions = this.f1659a.getImeOptions();
        this.L = imeOptions;
        this.f1659a.setImeOptions(imeOptions | 33554432);
        this.f1659a.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.O);
        post(this.P);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        if (z6) {
            o(this.f1659a, this.f1669k);
            Rect rect = this.f1670l;
            Rect rect2 = this.f1669k;
            rect.set(rect2.left, 0, rect2.right, i9 - i7);
            p pVar = this.f1668j;
            if (pVar != null) {
                pVar.a(this.f1670l, this.f1669k);
                return;
            }
            p pVar2 = new p(this.f1670l, this.f1669k, this.f1659a);
            this.f1668j = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        if (r()) {
            super.onMeasure(i6, i7);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == Integer.MIN_VALUE) {
            int i9 = this.G;
            size = i9 > 0 ? Math.min(i9, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.G;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i8 = this.G) > 0) {
            size = Math.min(i8, size);
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        Q(savedState.f1685c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1685c = r();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z6) {
        super.onWindowFocusChanged(z6);
        H();
    }

    public boolean r() {
        return this.A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i6, Rect rect) {
        if (this.F || !isFocusable()) {
            return false;
        }
        if (r()) {
            return super.requestFocus(i6, rect);
        }
        boolean zRequestFocus = this.f1659a.requestFocus(i6, rect);
        if (zRequestFocus) {
            Q(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.N = bundle;
    }

    public void setIconified(boolean z6) {
        if (z6) {
            x();
        } else {
            B();
        }
    }

    public void setIconifiedByDefault(boolean z6) {
        if (this.f1684z == z6) {
            return;
        }
        this.f1684z = z6;
        Q(z6);
        M();
    }

    public void setImeOptions(int i6) {
        this.f1659a.setImeOptions(i6);
    }

    public void setInputType(int i6) {
        this.f1659a.setInputType(i6);
    }

    public void setMaxWidth(int i6) {
        this.G = i6;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.f1681w = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1682x = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f1680v = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1683y = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.D = charSequence;
        M();
    }

    public void setQueryRefinementEnabled(boolean z6) {
        this.E = z6;
        y4.a aVar = this.B;
        if (aVar instanceof b0) {
            ((b0) aVar).w(z6 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.M = searchableInfo;
        if (searchableInfo != null) {
            N();
            M();
        }
        boolean zQ = q();
        this.H = zQ;
        if (zQ) {
            this.f1659a.setPrivateImeOptions("nm");
        }
        Q(r());
    }

    public void setSubmitButtonEnabled(boolean z6) {
        this.C = z6;
        Q(r());
    }

    public void setSuggestionsAdapter(y4.a aVar) {
        this.B = aVar;
        this.f1659a.setAdapter(aVar);
    }

    void v(int i6, String str, String str2) {
        getContext().startActivity(i("android.intent.action.SEARCH", null, null, str2, i6, str));
    }

    void x() {
        if (!TextUtils.isEmpty(this.f1659a.getText())) {
            this.f1659a.setText("");
            this.f1659a.requestFocus();
            this.f1659a.setImeVisibility(true);
        } else if (this.f1684z) {
            l lVar = this.f1681w;
            if (lVar == null || !lVar.a()) {
                clearFocus();
                Q(true);
            }
        }
    }

    boolean y(int i6, int i7, String str) {
        w(i6, 0, null);
        this.f1659a.setImeVisibility(false);
        m();
        return true;
    }

    boolean z(int i6) {
        I(i6);
        return true;
    }

    public SearchView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1669k = new Rect();
        this.f1670l = new Rect();
        this.f1671m = new int[2];
        this.f1672n = new int[2];
        this.O = new b();
        this.P = new c();
        this.Q = new WeakHashMap<>();
        f fVar = new f();
        this.R = fVar;
        this.S = new g();
        h hVar = new h();
        this.T = hVar;
        i iVar = new i();
        this.U = iVar;
        j jVar = new j();
        this.V = jVar;
        this.W = new a();
        h0 h0VarV = h0.v(context, attributeSet, i.j.f16929f2, i6, 0);
        q0.j0(this, context, i.j.f16929f2, attributeSet, h0VarV.r(), i6, 0);
        LayoutInflater.from(context).inflate(h0VarV.n(i.j.f16979p2, i.g.f16877r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(i.f.C);
        this.f1659a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1660b = findViewById(i.f.f16858y);
        View viewFindViewById = findViewById(i.f.B);
        this.f1661c = viewFindViewById;
        View viewFindViewById2 = findViewById(i.f.I);
        this.f1662d = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(i.f.f16856w);
        this.f1663e = imageView;
        ImageView imageView2 = (ImageView) findViewById(i.f.f16859z);
        this.f1664f = imageView2;
        ImageView imageView3 = (ImageView) findViewById(i.f.f16857x);
        this.f1665g = imageView3;
        ImageView imageView4 = (ImageView) findViewById(i.f.D);
        this.f1666h = imageView4;
        ImageView imageView5 = (ImageView) findViewById(i.f.A);
        this.f1673o = imageView5;
        q0.p0(viewFindViewById, h0VarV.g(i.j.f16984q2));
        q0.p0(viewFindViewById2, h0VarV.g(i.j.f17004u2));
        imageView.setImageDrawable(h0VarV.g(i.j.f16999t2));
        imageView2.setImageDrawable(h0VarV.g(i.j.f16969n2));
        imageView3.setImageDrawable(h0VarV.g(i.j.f16954k2));
        imageView4.setImageDrawable(h0VarV.g(i.j.f17014w2));
        imageView5.setImageDrawable(h0VarV.g(i.j.f16999t2));
        this.f1674p = h0VarV.g(i.j.f16994s2);
        m0.a(imageView, getResources().getString(i.h.f16892n));
        this.f1675q = h0VarV.n(i.j.f17009v2, i.g.f16876q);
        this.f1676r = h0VarV.n(i.j.f16959l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.W);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.S);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(h0VarV.a(i.j.f16974o2, true));
        int iF = h0VarV.f(i.j.f16939h2, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.f1679u = h0VarV.p(i.j.f16964m2);
        this.D = h0VarV.p(i.j.f16989r2);
        int iK = h0VarV.k(i.j.f16949j2, -1);
        if (iK != -1) {
            setImeOptions(iK);
        }
        int iK2 = h0VarV.k(i.j.f16944i2, -1);
        if (iK2 != -1) {
            setInputType(iK2);
        }
        setFocusable(h0VarV.a(i.j.f16934g2, true));
        h0VarV.x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1677s = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1678t = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f1667i = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        Q(this.f1684z);
        M();
    }
}
