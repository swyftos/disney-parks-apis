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
import androidx.core.view.r0;
import androidx.customview.view.AbsSavedState;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final o f1572n0 = null;
    private boolean A;
    c5.a B;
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
    private Runnable Q;
    private final WeakHashMap<String, Drawable.ConstantState> R;
    private final View.OnClickListener S;
    View.OnKeyListener T;
    private final TextView.OnEditorActionListener V;
    private final AdapterView.OnItemClickListener W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SearchAutoComplete f1573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f1574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f1575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f1576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ImageView f1577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ImageView f1578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ImageView f1579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final ImageView f1580h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f1581h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f1582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p f1583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f1584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Rect f1585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f1586m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextWatcher f1587m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f1588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ImageView f1589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Drawable f1590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f1591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f1592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Intent f1593s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Intent f1594t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CharSequence f1595u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private m f1596v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private l f1597w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View.OnFocusChangeListener f1598x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f1599y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1600z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1601c;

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
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1601c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeValue(Boolean.valueOf(this.f1601c));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1601c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1602e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SearchView f1603f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1604g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Runnable f1605h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, i.a.f12162p);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i6 = configuration.screenWidthDp;
            int i7 = configuration.screenHeightDp;
            if (i6 >= 960 && i7 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i6 < 600) {
                return (i6 < 640 || i7 < 480) ? 160 : 192;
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
            if (this.f1604g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1604g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1602e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1604g) {
                removeCallbacks(this.f1605h);
                post(this.f1605h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z5, int i6, Rect rect) {
            super.onFocusChanged(z5, i6, rect);
            this.f1603f.C();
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
                        this.f1603f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i6, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z5) {
            super.onWindowFocusChanged(z5);
            if (z5 && this.f1603f.hasFocus() && getVisibility() == 0) {
                this.f1604g = true;
                if (SearchView.p(getContext())) {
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

        void setImeVisibility(boolean z5) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z5) {
                this.f1604g = false;
                removeCallbacks(this.f1605h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1604g = true;
                    return;
                }
                this.f1604g = false;
                removeCallbacks(this.f1605h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f1603f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i6) {
            super.setThreshold(i6);
            this.f1602e = i6;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i6) {
            super(context, attributeSet, i6);
            this.f1605h = new a();
            this.f1602e = getThreshold();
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
            SearchView.this.B(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.I();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c5.a aVar = SearchView.this.B;
            if (aVar instanceof b0) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z5) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1598x;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z5);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            SearchView.this.a();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1577e) {
                searchView.y();
                return;
            }
            if (view == searchView.f1579g) {
                searchView.u();
                return;
            }
            if (view == searchView.f1578f) {
                searchView.z();
            } else if (view == searchView.f1580h) {
                searchView.D();
            } else if (view == searchView.f1573a) {
                searchView.k();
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
            if (searchView.f1573a.isPopupShowing() && SearchView.this.f1573a.getListSelection() != -1) {
                return SearchView.this.A(view, i6, keyEvent);
            }
            if (SearchView.this.f1573a.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i6 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.s(0, null, searchView2.f1573a.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
            SearchView.this.z();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            SearchView.this.v(i6, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
            SearchView.this.w(i6);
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
        private final View f1617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f1618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f1619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f1620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f1621e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1622f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1621e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1618b = new Rect();
            this.f1620d = new Rect();
            this.f1619c = new Rect();
            a(rect, rect2);
            this.f1617a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1618b.set(rect);
            this.f1620d.set(rect);
            Rect rect3 = this.f1620d;
            int i6 = this.f1621e;
            rect3.inset(-i6, -i6);
            this.f1619c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z5;
            boolean z6;
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z7 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z6 = this.f1622f;
                    if (z6 && !this.f1620d.contains(x5, y5)) {
                        z7 = z6;
                        z5 = false;
                    }
                } else if (action != 3) {
                    z5 = true;
                    z7 = false;
                } else {
                    z6 = this.f1622f;
                    this.f1622f = false;
                }
                z7 = z6;
                z5 = true;
            } else if (this.f1618b.contains(x5, y5)) {
                this.f1622f = true;
                z5 = true;
            } else {
                z5 = true;
                z7 = false;
            }
            if (!z7) {
                return false;
            }
            if (!z5 || this.f1619c.contains(x5, y5)) {
                Rect rect = this.f1619c;
                motionEvent.setLocation(x5 - rect.left, y5 - rect.top);
            } else {
                motionEvent.setLocation(this.f1617a.getWidth() / 2, this.f1617a.getHeight() / 2);
            }
            return this.f1617a.dispatchTouchEvent(motionEvent);
        }
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.L);
    }

    private void E() {
        post(this.O);
    }

    private void F(int i6) {
        Editable text = this.f1573a.getText();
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

    private void H() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f1573a.getText());
        this.f1579g.setVisibility(!zIsEmpty || (this.f1600z && !this.K) ? 0 : 8);
        Drawable drawable = this.f1579g.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void J() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1573a;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m(queryHint));
    }

    private void K() {
        this.f1573a.setThreshold(this.M.getSuggestThreshold());
        this.f1573a.setImeOptions(this.M.getImeOptions());
        int inputType = this.M.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.M.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f1573a.setInputType(inputType);
        c5.a aVar = this.B;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.M.getSuggestAuthority() != null) {
            b0 b0Var = new b0(getContext(), this, this.M, this.R);
            this.B = b0Var;
            this.f1573a.setAdapter(b0Var);
            ((b0) this.B).w(this.E ? 2 : 1);
        }
    }

    private void L() {
        this.f1576d.setVisibility((q() && (this.f1578f.getVisibility() == 0 || this.f1580h.getVisibility() == 0)) ? 0 : 8);
    }

    private void M(boolean z5) {
        this.f1578f.setVisibility((this.C && q() && hasFocus() && (z5 || !this.H)) ? 0 : 8);
    }

    private void N(boolean z5) {
        this.A = z5;
        int i6 = 8;
        int i7 = z5 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f1573a.getText());
        this.f1577e.setVisibility(i7);
        M(!zIsEmpty);
        this.f1574b.setVisibility(z5 ? 8 : 0);
        if (this.f1589o.getDrawable() != null && !this.f1600z) {
            i6 = 0;
        }
        this.f1589o.setVisibility(i6);
        H();
        O(zIsEmpty);
        L();
    }

    private void O(boolean z5) {
        int i6 = 8;
        if (this.H && !o() && z5) {
            this.f1578f.setVisibility(8);
            i6 = 0;
        }
        this.f1580h.setVisibility(i6);
    }

    private Intent f(String str, Uri uri, String str2, String str3, int i6, String str4) {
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

    private Intent g(Cursor cursor, int i6, String str) {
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
                return f(str2, strN3 == null ? null : Uri.parse(strN3), b0.n(cursor, "suggest_intent_extra_data"), b0.n(cursor, "suggest_intent_query"), i6, str);
            } catch (RuntimeException unused) {
                cursor.getPosition();
                return null;
            }
        } catch (RuntimeException unused2) {
            return null;
        }
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(i.d.f12188g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(i.d.f12189h);
    }

    private Intent h(Intent intent, SearchableInfo searchableInfo) {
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

    private Intent i(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void j() {
        this.f1573a.dismissDropDown();
    }

    private void l(View view, Rect rect) {
        view.getLocationInWindow(this.f1586m);
        getLocationInWindow(this.f1588n);
        int[] iArr = this.f1586m;
        int i6 = iArr[1];
        int[] iArr2 = this.f1588n;
        int i7 = i6 - iArr2[1];
        int i8 = iArr[0] - iArr2[0];
        rect.set(i8, i7, view.getWidth() + i8, view.getHeight() + i7);
    }

    private CharSequence m(CharSequence charSequence) {
        if (!this.f1600z || this.f1590p == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f1573a.getTextSize()) * 1.25d);
        this.f1590p.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1590p), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean n() {
        Intent intent;
        SearchableInfo searchableInfo = this.M;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.M.getVoiceSearchLaunchWebSearch()) {
                intent = this.f1593s;
            } else {
                intent = this.M.getVoiceSearchLaunchRecognizer() ? this.f1594t : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean p(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean q() {
        return (this.C || this.H) && !o();
    }

    private void r(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException unused) {
            intent.toString();
        }
    }

    private void setQuery(CharSequence charSequence) {
        this.f1573a.setText(charSequence);
        this.f1573a.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    private boolean t(int i6, int i7, String str) {
        Cursor cursorB = this.B.b();
        if (cursorB == null || !cursorB.moveToPosition(i6)) {
            return false;
        }
        r(g(cursorB, i7, str));
        return true;
    }

    boolean A(View view, int i6, KeyEvent keyEvent) {
        if (this.M != null && this.B != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i6 == 66 || i6 == 84 || i6 == 61) {
                return v(this.f1573a.getListSelection(), 0, null);
            }
            if (i6 == 21 || i6 == 22) {
                this.f1573a.setSelection(i6 == 21 ? 0 : this.f1573a.length());
                this.f1573a.setListSelection(0);
                this.f1573a.clearListSelection();
                this.f1573a.b();
                return true;
            }
            if (i6 == 19) {
                this.f1573a.getListSelection();
                return false;
            }
        }
        return false;
    }

    void B(CharSequence charSequence) {
        Editable text = this.f1573a.getText();
        this.J = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        M(!zIsEmpty);
        O(zIsEmpty);
        H();
        L();
        if (this.f1596v != null && !TextUtils.equals(charSequence, this.I)) {
            this.f1596v.a(charSequence.toString());
        }
        this.I = charSequence.toString();
    }

    void C() {
        N(o());
        E();
        if (this.f1573a.hasFocus()) {
            k();
        }
    }

    void D() {
        SearchableInfo searchableInfo = this.M;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(i(this.f1593s, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(h(this.f1594t, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    public void G(CharSequence charSequence, boolean z5) {
        this.f1573a.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1573a;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.J = charSequence;
        }
        if (!z5 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        z();
    }

    void I() {
        int[] iArr = this.f1573a.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1575c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1576d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    void a() {
        if (this.f1582i.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1575c.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = o0.b(this);
            int dimensionPixelSize = this.f1600z ? resources.getDimensionPixelSize(i.d.f12186e) + resources.getDimensionPixelSize(i.d.f12187f) : 0;
            this.f1573a.getDropDownBackground().getPadding(rect);
            this.f1573a.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f1573a.setDropDownWidth((((this.f1582i.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.F = true;
        super.clearFocus();
        this.f1573a.clearFocus();
        this.f1573a.setImeVisibility(false);
        this.F = false;
    }

    public int getImeOptions() {
        return this.f1573a.getImeOptions();
    }

    public int getInputType() {
        return this.f1573a.getInputType();
    }

    public int getMaxWidth() {
        return this.G;
    }

    public CharSequence getQuery() {
        return this.f1573a.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.D;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.M;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1595u : getContext().getText(this.M.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f1592r;
    }

    int getSuggestionRowLayout() {
        return this.f1591q;
    }

    public c5.a getSuggestionsAdapter() {
        return this.B;
    }

    void k() {
        k.a(this.f1573a);
    }

    public boolean o() {
        return this.A;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewCollapsed() {
        G("", false);
        clearFocus();
        N(true);
        this.f1573a.setImeOptions(this.L);
        this.K = false;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewExpanded() {
        if (this.K) {
            return;
        }
        this.K = true;
        int imeOptions = this.f1573a.getImeOptions();
        this.L = imeOptions;
        this.f1573a.setImeOptions(imeOptions | 33554432);
        this.f1573a.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.O);
        post(this.Q);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (z5) {
            l(this.f1573a, this.f1584k);
            Rect rect = this.f1585l;
            Rect rect2 = this.f1584k;
            rect.set(rect2.left, 0, rect2.right, i9 - i7);
            p pVar = this.f1583j;
            if (pVar != null) {
                pVar.a(this.f1585l, this.f1584k);
                return;
            }
            p pVar2 = new p(this.f1585l, this.f1584k, this.f1573a);
            this.f1583j = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        if (o()) {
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
        N(savedState.f1601c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1601c = o();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        E();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i6, Rect rect) {
        if (this.F || !isFocusable()) {
            return false;
        }
        if (o()) {
            return super.requestFocus(i6, rect);
        }
        boolean zRequestFocus = this.f1573a.requestFocus(i6, rect);
        if (zRequestFocus) {
            N(false);
        }
        return zRequestFocus;
    }

    void s(int i6, String str, String str2) {
        getContext().startActivity(f("android.intent.action.SEARCH", null, null, str2, i6, str));
    }

    public void setAppSearchData(Bundle bundle) {
        this.N = bundle;
    }

    public void setIconified(boolean z5) {
        if (z5) {
            u();
        } else {
            y();
        }
    }

    public void setIconifiedByDefault(boolean z5) {
        if (this.f1600z == z5) {
            return;
        }
        this.f1600z = z5;
        N(z5);
        J();
    }

    public void setImeOptions(int i6) {
        this.f1573a.setImeOptions(i6);
    }

    public void setInputType(int i6) {
        this.f1573a.setInputType(i6);
    }

    public void setMaxWidth(int i6) {
        this.G = i6;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.f1597w = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1598x = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f1596v = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1599y = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.D = charSequence;
        J();
    }

    public void setQueryRefinementEnabled(boolean z5) {
        this.E = z5;
        c5.a aVar = this.B;
        if (aVar instanceof b0) {
            ((b0) aVar).w(z5 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.M = searchableInfo;
        if (searchableInfo != null) {
            K();
            J();
        }
        boolean zN = n();
        this.H = zN;
        if (zN) {
            this.f1573a.setPrivateImeOptions("nm");
        }
        N(o());
    }

    public void setSubmitButtonEnabled(boolean z5) {
        this.C = z5;
        N(o());
    }

    public void setSuggestionsAdapter(c5.a aVar) {
        this.B = aVar;
        this.f1573a.setAdapter(aVar);
    }

    void u() {
        if (!TextUtils.isEmpty(this.f1573a.getText())) {
            this.f1573a.setText("");
            this.f1573a.requestFocus();
            this.f1573a.setImeVisibility(true);
        } else if (this.f1600z) {
            l lVar = this.f1597w;
            if (lVar == null || !lVar.a()) {
                clearFocus();
                N(true);
            }
        }
    }

    boolean v(int i6, int i7, String str) {
        t(i6, 0, null);
        this.f1573a.setImeVisibility(false);
        j();
        return true;
    }

    boolean w(int i6) {
        F(i6);
        return true;
    }

    protected void x(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void y() {
        N(false);
        this.f1573a.requestFocus();
        this.f1573a.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1599y;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void z() {
        Editable text = this.f1573a.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f1596v;
        if (mVar == null || !mVar.b(text.toString())) {
            if (this.M != null) {
                s(0, null, text.toString());
            }
            this.f1573a.setImeVisibility(false);
            j();
        }
    }

    public SearchView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1584k = new Rect();
        this.f1585l = new Rect();
        this.f1586m = new int[2];
        this.f1588n = new int[2];
        this.O = new b();
        this.Q = new c();
        this.R = new WeakHashMap<>();
        f fVar = new f();
        this.S = fVar;
        this.T = new g();
        h hVar = new h();
        this.V = hVar;
        i iVar = new i();
        this.W = iVar;
        j jVar = new j();
        this.f1581h0 = jVar;
        this.f1587m0 = new a();
        h0 h0VarV = h0.v(context, attributeSet, i.j.f12314f2, i6, 0);
        r0.l0(this, context, i.j.f12314f2, attributeSet, h0VarV.r(), i6, 0);
        LayoutInflater.from(context).inflate(h0VarV.n(i.j.f12364p2, i.g.f12262r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(i.f.C);
        this.f1573a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1574b = findViewById(i.f.f12243y);
        View viewFindViewById = findViewById(i.f.B);
        this.f1575c = viewFindViewById;
        View viewFindViewById2 = findViewById(i.f.I);
        this.f1576d = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(i.f.f12241w);
        this.f1577e = imageView;
        ImageView imageView2 = (ImageView) findViewById(i.f.f12244z);
        this.f1578f = imageView2;
        ImageView imageView3 = (ImageView) findViewById(i.f.f12242x);
        this.f1579g = imageView3;
        ImageView imageView4 = (ImageView) findViewById(i.f.D);
        this.f1580h = imageView4;
        ImageView imageView5 = (ImageView) findViewById(i.f.A);
        this.f1589o = imageView5;
        r0.r0(viewFindViewById, h0VarV.g(i.j.f12369q2));
        r0.r0(viewFindViewById2, h0VarV.g(i.j.f12389u2));
        imageView.setImageDrawable(h0VarV.g(i.j.f12384t2));
        imageView2.setImageDrawable(h0VarV.g(i.j.f12354n2));
        imageView3.setImageDrawable(h0VarV.g(i.j.f12339k2));
        imageView4.setImageDrawable(h0VarV.g(i.j.f12399w2));
        imageView5.setImageDrawable(h0VarV.g(i.j.f12384t2));
        this.f1590p = h0VarV.g(i.j.f12379s2);
        m0.a(imageView, getResources().getString(i.h.f12277n));
        this.f1591q = h0VarV.n(i.j.f12394v2, i.g.f12261q);
        this.f1592r = h0VarV.n(i.j.f12344l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f1587m0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.T);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(h0VarV.a(i.j.f12359o2, true));
        int iF = h0VarV.f(i.j.f12324h2, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.f1595u = h0VarV.p(i.j.f12349m2);
        this.D = h0VarV.p(i.j.f12374r2);
        int iK = h0VarV.k(i.j.f12334j2, -1);
        if (iK != -1) {
            setImeOptions(iK);
        }
        int iK2 = h0VarV.k(i.j.f12329i2, -1);
        if (iK2 != -1) {
            setInputType(iK2);
        }
        setFocusable(h0VarV.a(i.j.f12319g2, true));
        h0VarV.x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1593s = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1594t = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f1582i = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        N(this.f1600z);
        J();
    }
}
