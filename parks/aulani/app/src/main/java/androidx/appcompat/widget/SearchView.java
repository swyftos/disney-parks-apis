package androidx.appcompat.widget;

import android.R;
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
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.view.ViewCompat;
import androidx.cursoradapter.widget.CursorAdapter;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {
    static final boolean DBG = false;
    private static final String IME_OPTION_NO_MICROPHONE = "nm";
    static final String LOG_TAG = "SearchView";
    static final PreQAutoCompleteTextViewReflector PRE_API_29_HIDDEN_METHOD_INVOKER = null;
    private Bundle mAppSearchData;
    private boolean mClearingFocus;
    final ImageView mCloseButton;
    private final ImageView mCollapsedIcon;
    private int mCollapsedImeOptions;
    private final CharSequence mDefaultQueryHint;
    private final View mDropDownAnchor;
    private boolean mExpandedInActionView;
    final ImageView mGoButton;
    private boolean mIconified;
    private boolean mIconifiedByDefault;
    private int mMaxWidth;
    private CharSequence mOldQueryText;
    private final View.OnClickListener mOnClickListener;
    private OnCloseListener mOnCloseListener;
    private final TextView.OnEditorActionListener mOnEditorActionListener;
    private final AdapterView.OnItemClickListener mOnItemClickListener;
    private final AdapterView.OnItemSelectedListener mOnItemSelectedListener;
    private OnQueryTextListener mOnQueryChangeListener;
    View.OnFocusChangeListener mOnQueryTextFocusChangeListener;
    private View.OnClickListener mOnSearchClickListener;
    private OnSuggestionListener mOnSuggestionListener;
    private final WeakHashMap<String, Drawable.ConstantState> mOutsideDrawablesCache;
    private CharSequence mQueryHint;
    private boolean mQueryRefinement;
    private Runnable mReleaseCursorRunnable;
    final ImageView mSearchButton;
    private final View mSearchEditFrame;
    private final Drawable mSearchHintIcon;
    private final View mSearchPlate;
    final SearchAutoComplete mSearchSrcTextView;
    private Rect mSearchSrcTextViewBounds;
    private Rect mSearchSrtTextViewBoundsExpanded;
    SearchableInfo mSearchable;
    private final View mSubmitArea;
    private boolean mSubmitButtonEnabled;
    private final int mSuggestionCommitIconResId;
    private final int mSuggestionRowLayout;
    CursorAdapter mSuggestionsAdapter;
    private int[] mTemp;
    private int[] mTemp2;
    View.OnKeyListener mTextKeyListener;
    private TextWatcher mTextWatcher;
    private UpdatableTouchDelegate mTouchDelegate;
    private final Runnable mUpdateDrawableStateRunnable;
    private CharSequence mUserQuery;
    private final Intent mVoiceAppSearchIntent;
    final ImageView mVoiceButton;
    private boolean mVoiceButtonEnabled;
    private final Intent mVoiceWebSearchIntent;

    static class Api29Impl {
        private Api29Impl() {
        }

        static void setInputMethodMode(SearchAutoComplete r0, int r1) {
            r0.setInputMethodMode(r1);
        }

        static void refreshAutoCompleteResults(AutoCompleteTextView r0) {
            r0.refreshAutoCompleteResults();
        }
    }

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<SearchView> {
        private int mIconifiedByDefaultId;
        private int mImeOptionsId;
        private int mMaxWidthId;
        private boolean mPropertiesMapped;
        private int mQueryHintId;

        @Override // android.view.inspector.InspectionCompanion
        public /* bridge */ /* synthetic */ void readProperties(SearchView r1, PropertyReader r2) {
            readProperties2(r1, r2);
        }

        public InspectionCompanion() {
            this.mPropertiesMapped = false;
        }

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(PropertyMapper r3) {
            this.mImeOptionsId = r3.mapInt("imeOptions", R.attr.imeOptions);
            this.mMaxWidthId = r3.mapInt("maxWidth", R.attr.maxWidth);
            this.mIconifiedByDefaultId = r3.mapBoolean("iconifiedByDefault", androidx.appcompat.R.attr.iconifiedByDefault);
            this.mQueryHintId = r3.mapObject("queryHint", androidx.appcompat.R.attr.queryHint);
            this.mPropertiesMapped = true;
        }

        /* JADX INFO: renamed from: readProperties, reason: avoid collision after fix types in other method */
        public void readProperties2(SearchView r3, PropertyReader r4) {
            if (this.mPropertiesMapped == false) goto L7;
            r4.readInt(this.mImeOptionsId, r3.getImeOptions());
            r4.readInt(this.mMaxWidthId, r3.getMaxWidth());
            r4.readBoolean(this.mIconifiedByDefaultId, r3.isIconfiedByDefault());
            r4.readObject(this.mQueryHintId, r3.getQueryHint());
            return;
        L7:
            throw new android.view.inspector.InspectionCompanion.UninitializedPropertyMapException();
        }
    }

    public interface OnCloseListener {
        boolean onClose();
    }

    public interface OnQueryTextListener {
        boolean onQueryTextChange(String r1);

        boolean onQueryTextSubmit(String r1);
    }

    public interface OnSuggestionListener {
        boolean onSuggestionClick(int r1);

        boolean onSuggestionSelect(int r1);
    }

    private static class PreQAutoCompleteTextViewReflector {
        private Method mDoAfterTextChanged;
        private Method mDoBeforeTextChanged;
        private Method mEnsureImeVisible;

        PreQAutoCompleteTextViewReflector() {
            this.mDoBeforeTextChanged = null;
            this.mDoAfterTextChanged = null;
            this.mEnsureImeVisible = null;
            preApi29Check();
            Method r2 = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);     // Catch: NoSuchMethodException -> L7
            this.mDoBeforeTextChanged = r2;     // Catch: NoSuchMethodException -> L7
            r2.setAccessible(true);     // Catch: NoSuchMethodException -> L7
        L10:
            Method r3 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);     // Catch: NoSuchMethodException -> L8
            this.mDoAfterTextChanged = r3;     // Catch: NoSuchMethodException -> L8
            r3.setAccessible(true);     // Catch: NoSuchMethodException -> L8
        L14:
            Method r0 = AutoCompleteTextView.class.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L9
            this.mEnsureImeVisible = r0;     // Catch: NoSuchMethodException -> L9
            r0.setAccessible(true);     // Catch: NoSuchMethodException -> L9
            return;
        }

        void doBeforeTextChanged(AutoCompleteTextView r2) {
            preApi29Check();
            Method r1 = this.mDoBeforeTextChanged;
            if (r1 != null) goto L8;
            return;
        L8:
            r1.invoke(r2, new Object[0]);     // Catch: Exception -> L7
            return;
        }

        void doAfterTextChanged(AutoCompleteTextView r2) {
            preApi29Check();
            Method r1 = this.mDoAfterTextChanged;
            if (r1 != null) goto L8;
            return;
        L8:
            r1.invoke(r2, new Object[0]);     // Catch: Exception -> L7
            return;
        }

        void ensureImeVisible(AutoCompleteTextView r2) {
            preApi29Check();
            Method r1 = this.mEnsureImeVisible;
            if (r1 != null) goto L8;
            return;
        L8:
            r1.invoke(r2, new Object[]{true});     // Catch: Exception -> L7
            return;
        }

        private static void preApi29Check() {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean isIconified;

        SavedState(Parcelable r1) {
            super(r1);
        }

        public SavedState(Parcel r1, ClassLoader r2) {
            super(r1, r2);
            this.isIconified = ((Boolean) r1.readValue(null)).booleanValue();
        }

        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeValue(Boolean.valueOf(this.isIconified));
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.isIconified + "}";
        }

        static {
            CREATOR = new AnonymousClass1();
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        private boolean mHasPendingShowSoftInputRequest;
        final Runnable mRunShowSoftInputIfNecessary;
        private SearchView mSearchView;
        private int mThreshold;

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence r1) {
        }

        public SearchAutoComplete(Context r2) {
            this(r2, null);
        }

        public SearchAutoComplete(Context r2, AttributeSet r3) {
            this(r2, r3, androidx.appcompat.R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context r1, AttributeSet r2, int r3) {
            super(r1, r2, r3);
            this.mRunShowSoftInputIfNecessary = new AnonymousClass1(this);
            this.mThreshold = getThreshold();
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        void setSearchView(SearchView r1) {
            this.mSearchView = r1;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int r1) {
            super.setThreshold(r1);
            this.mThreshold = r1;
        }

        boolean isEmpty() {
            if (TextUtils.getTrimmedLength(getText()) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean r1) {
            super.onWindowFocusChanged(r1);
            if (r1 == true) goto L5;
            return;
        L5:
            if (this.mSearchView.hasFocus() == true) goto L7;
            return;
        L7:
            if (getVisibility() != 0) goto L14;
            this.mHasPendingShowSoftInputRequest = true;
            if (SearchView.isLandscapeMode(getContext()) == false) goto L15;
            ensureImeVisible();
            return;
        L15:
            return;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean r1, int r2, Rect r3) {
            super.onFocusChanged(r1, r2, r3);
            this.mSearchView.onTextFocusChanged();
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            if (this.mThreshold > 0) goto L5;
            return true;
        L5:
            if (super.enoughToFilter() == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int r3, KeyEvent r4) {
            if (r3 != 4) goto L24;
            if (r4.getAction() != 0) goto L13;
            if (r4.getRepeatCount() != 0) goto L13;
            KeyEvent.DispatcherState r5 = getKeyDispatcherState();
            if (r5 == null) goto L11;
            r5.startTracking(r4, this);
        L11:
            return true;
        L13:
            if (r4.getAction() != 1) goto L24;
            KeyEvent.DispatcherState r0 = getKeyDispatcherState();
            if (r0 == null) goto L18;
            r0.handleUpEvent(r4);
        L18:
            if (r4.isTracking() == false) goto L24;
            if (r4.isCanceled() == true) goto L24;
            this.mSearchView.clearFocus();
            setImeVisibility(false);
            return true;
        L24:
            return super.onKeyPreIme(r3, r4);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration r3 = getResources().getConfiguration();
            int r0 = r3.screenWidthDp;
            int r1 = r3.screenHeightDp;
            if (r0 < 960) goto L11;
            if (r1 < 720) goto L11;
            if (r3.orientation != 2) goto L11;
            return 256;
        L11:
            if (r0 < 600) goto L13;
            return 192;
        L13:
            if (r0 >= 640) goto L15;
            return 160;
        L15:
            if (r1 >= 480) goto L22;
            return 160;
        L22:
            return 192;
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo r2) {
            InputConnection r3 = super.onCreateInputConnection(r2);
            if (this.mHasPendingShowSoftInputRequest == false) goto L5;
            removeCallbacks(this.mRunShowSoftInputIfNecessary);
            post(this.mRunShowSoftInputIfNecessary);
        L5:
            return r3;
        }

        void showSoftInputIfNecessary() {
            if (this.mHasPendingShowSoftInputRequest == false) goto L6;
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
            this.mHasPendingShowSoftInputRequest = false;
            return;
        }

        void setImeVisibility(boolean r3) {
            InputMethodManager r0 = (InputMethodManager) getContext().getSystemService("input_method");
            if (r3 == true) goto L7;
            this.mHasPendingShowSoftInputRequest = false;
            removeCallbacks(this.mRunShowSoftInputIfNecessary);
            r0.hideSoftInputFromWindow(getWindowToken(), 0);
            return;
        L7:
            if (r0.isActive(this) == false) goto L10;
            this.mHasPendingShowSoftInputRequest = false;
            removeCallbacks(this.mRunShowSoftInputIfNecessary);
            r0.showSoftInput(this, 0);
            return;
        L10:
            this.mHasPendingShowSoftInputRequest = true;
        }

        void ensureImeVisible() {
            Api29Impl.setInputMethodMode(this, 1);
            if (enoughToFilter() == false) goto L6;
            showDropDown();
            return;
        }
    }

    private static class UpdatableTouchDelegate extends TouchDelegate {
        private final Rect mActualBounds;
        private boolean mDelegateTargeted;
        private final View mDelegateView;
        private final int mSlop;
        private final Rect mSlopBounds;
        private final Rect mTargetBounds;

        public UpdatableTouchDelegate(Rect r2, Rect r3, View r4) {
            super(r2, r4);
            this.mSlop = ViewConfiguration.get(r4.getContext()).getScaledTouchSlop();
            this.mTargetBounds = new Rect();
            this.mSlopBounds = new Rect();
            this.mActualBounds = new Rect();
            setBounds(r2, r3);
            this.mDelegateView = r4;
        }

        public void setBounds(Rect r3, Rect r4) {
            this.mTargetBounds.set(r3);
            this.mSlopBounds.set(r3);
            Rect r5 = this.mSlopBounds;
            int r0 = this.mSlop;
            r5.inset(-r0, -r0);
            this.mActualBounds.set(r4);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent r9) {
            int r0 = (int) r9.getX();
            int r1 = (int) r9.getY();
            int r2 = r9.getAction();
            boolean r5 = true;
            if (r2 == 0) goto L17;
            if (r2 == 1) goto L10;
            if (r2 == 2) goto L10;
            if (r2 != 3) goto L19;
            boolean r3 = this.mDelegateTargeted;
            this.mDelegateTargeted = false;
        L15:
            r5 = r3;
            boolean r4 = true;
        L20:
            if (r5 == false) goto L28;
            if (r4 == true) goto L23;
        L25:
            r9.setLocation(r0 - this.mActualBounds.left, r1 - this.mActualBounds.top);
        L27:
            return this.mDelegateView.dispatchTouchEvent(r9);
        L23:
            if (this.mActualBounds.contains(r0, r1) == true) goto L25;
            r9.setLocation(this.mDelegateView.getWidth() / 2, this.mDelegateView.getHeight() / 2);
            goto L27
        L28:
            return false;
        L19:
            r4 = true;
            r5 = false;
        L10:
            r3 = this.mDelegateTargeted;
            if (r3 == false) goto L15;
            if (this.mSlopBounds.contains(r0, r1) == true) goto L15;
            r5 = r3;
            r4 = false;
            goto L20
        L17:
            if (this.mTargetBounds.contains(r0, r1) == false) goto L19;
            this.mDelegateTargeted = true;
            r4 = true;
            goto L20
        }
    }

    static {
        PRE_API_29_HIDDEN_METHOD_INVOKER = null;
    }

    public SearchView(Context r2) {
        this(r2, null);
    }

    public SearchView(Context r2, AttributeSet r3) {
        this(r2, r3, androidx.appcompat.R.attr.searchViewStyle);
    }

    public SearchView(Context r17, AttributeSet r18, int r19) {
        super(r17, r18, r19);
        this.mSearchSrcTextViewBounds = new Rect();
        this.mSearchSrtTextViewBoundsExpanded = new Rect();
        this.mTemp = new int[2];
        this.mTemp2 = new int[2];
        this.mUpdateDrawableStateRunnable = new AnonymousClass1(this);
        this.mReleaseCursorRunnable = new AnonymousClass2(this);
        this.mOutsideDrawablesCache = new WeakHashMap();
        View.OnClickListener r7 = new AnonymousClass5(this);
        this.mOnClickListener = r7;
        this.mTextKeyListener = new AnonymousClass6(this);
        TextView.OnEditorActionListener r8 = new AnonymousClass7(this);
        this.mOnEditorActionListener = r8;
        AdapterView.OnItemClickListener r9 = new AnonymousClass8(this);
        this.mOnItemClickListener = r9;
        AdapterView.OnItemSelectedListener r10 = new AnonymousClass9(this);
        this.mOnItemSelectedListener = r10;
        this.mTextWatcher = new AnonymousClass10(this);
        TintTypedArray r12 = TintTypedArray.obtainStyledAttributes(r17, r18, androidx.appcompat.R.styleable.SearchView, r19, 0);
        ViewCompat.saveAttributeDataForStyleable(this, r17, androidx.appcompat.R.styleable.SearchView, r18, r12.getWrappedTypeArray(), r19, 0);
        LayoutInflater.from(r17).inflate(r12.getResourceId(androidx.appcompat.R.styleable.SearchView_layout, androidx.appcompat.R.layout.abc_search_view), this, true);
        SearchAutoComplete r1 = (SearchAutoComplete) findViewById(androidx.appcompat.R.id.search_src_text);
        this.mSearchSrcTextView = r1;
        r1.setSearchView(this);
        this.mSearchEditFrame = findViewById(androidx.appcompat.R.id.search_edit_frame);
        View r2 = findViewById(androidx.appcompat.R.id.search_plate);
        this.mSearchPlate = r2;
        View r4 = findViewById(androidx.appcompat.R.id.submit_area);
        this.mSubmitArea = r4;
        ImageView r5 = (ImageView) findViewById(androidx.appcompat.R.id.search_button);
        this.mSearchButton = r5;
        ImageView r6 = (ImageView) findViewById(androidx.appcompat.R.id.search_go_btn);
        this.mGoButton = r6;
        ImageView r13 = (ImageView) findViewById(androidx.appcompat.R.id.search_close_btn);
        this.mCloseButton = r13;
        ImageView r14 = (ImageView) findViewById(androidx.appcompat.R.id.search_voice_btn);
        this.mVoiceButton = r14;
        ImageView r15 = (ImageView) findViewById(androidx.appcompat.R.id.search_mag_icon);
        this.mCollapsedIcon = r15;
        ViewCompat.setBackground(r2, r12.getDrawable(androidx.appcompat.R.styleable.SearchView_queryBackground));
        ViewCompat.setBackground(r4, r12.getDrawable(androidx.appcompat.R.styleable.SearchView_submitBackground));
        r5.setImageDrawable(r12.getDrawable(androidx.appcompat.R.styleable.SearchView_searchIcon));
        r6.setImageDrawable(r12.getDrawable(androidx.appcompat.R.styleable.SearchView_goIcon));
        r13.setImageDrawable(r12.getDrawable(androidx.appcompat.R.styleable.SearchView_closeIcon));
        r14.setImageDrawable(r12.getDrawable(androidx.appcompat.R.styleable.SearchView_voiceIcon));
        r15.setImageDrawable(r12.getDrawable(androidx.appcompat.R.styleable.SearchView_searchIcon));
        this.mSearchHintIcon = r12.getDrawable(androidx.appcompat.R.styleable.SearchView_searchHintIcon);
        TooltipCompat.setTooltipText(r5, getResources().getString(androidx.appcompat.R.string.abc_searchview_description_search));
        this.mSuggestionRowLayout = r12.getResourceId(androidx.appcompat.R.styleable.SearchView_suggestionRowLayout, androidx.appcompat.R.layout.abc_search_dropdown_item_icons_2line);
        this.mSuggestionCommitIconResId = r12.getResourceId(androidx.appcompat.R.styleable.SearchView_commitIcon, 0);
        r5.setOnClickListener(r7);
        r13.setOnClickListener(r7);
        r6.setOnClickListener(r7);
        r14.setOnClickListener(r7);
        r1.setOnClickListener(r7);
        r1.addTextChangedListener(this.mTextWatcher);
        r1.setOnEditorActionListener(r8);
        r1.setOnItemClickListener(r9);
        r1.setOnItemSelectedListener(r10);
        r1.setOnKeyListener(this.mTextKeyListener);
        r1.setOnFocusChangeListener(new AnonymousClass3(this));
        setIconifiedByDefault(r12.getBoolean(androidx.appcompat.R.styleable.SearchView_iconifiedByDefault, true));
        int r3 = r12.getDimensionPixelSize(androidx.appcompat.R.styleable.SearchView_android_maxWidth, -1);
        if (r3 == (-1)) goto L5;
        setMaxWidth(r3);
    L5:
        this.mDefaultQueryHint = r12.getText(androidx.appcompat.R.styleable.SearchView_defaultQueryHint);
        this.mQueryHint = r12.getText(androidx.appcompat.R.styleable.SearchView_queryHint);
        int r11 = r12.getInt(androidx.appcompat.R.styleable.SearchView_android_imeOptions, -1);
        if (r11 == (-1)) goto L8;
        setImeOptions(r11);
    L8:
        int r16 = r12.getInt(androidx.appcompat.R.styleable.SearchView_android_inputType, -1);
        if (r16 == (-1)) goto L11;
        setInputType(r16);
    L11:
        setFocusable(r12.getBoolean(androidx.appcompat.R.styleable.SearchView_android_focusable, true));
        r12.recycle();
        Intent r20 = new Intent("android.speech.action.WEB_SEARCH");
        this.mVoiceWebSearchIntent = r20;
        r20.addFlags(268435456);
        r20.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent r21 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.mVoiceAppSearchIntent = r21;
        r21.addFlags(268435456);
        View r22 = findViewById(r1.getDropDownAnchor());
        this.mDropDownAnchor = r22;
        if (r22 == null) goto L14;
        r22.addOnLayoutChangeListener(new AnonymousClass4(this));
    L14:
        updateViewsVisibility(this.mIconifiedByDefault);
        updateQueryHint();
    }

    int getSuggestionRowLayout() {
        return this.mSuggestionRowLayout;
    }

    int getSuggestionCommitIconResId() {
        return this.mSuggestionCommitIconResId;
    }

    public void setSearchableInfo(SearchableInfo r2) {
        this.mSearchable = r2;
        if (r2 == null) goto L5;
        updateSearchAutoComplete();
        updateQueryHint();
    L5:
        boolean r3 = hasVoiceSearch();
        this.mVoiceButtonEnabled = r3;
        if (r3 == false) goto L8;
        this.mSearchSrcTextView.setPrivateImeOptions(IME_OPTION_NO_MICROPHONE);
    L8:
        updateViewsVisibility(isIconified());
    }

    public void setAppSearchData(Bundle r1) {
        this.mAppSearchData = r1;
    }

    public void setImeOptions(int r1) {
        this.mSearchSrcTextView.setImeOptions(r1);
    }

    public int getImeOptions() {
        return this.mSearchSrcTextView.getImeOptions();
    }

    public void setInputType(int r1) {
        this.mSearchSrcTextView.setInputType(r1);
    }

    public int getInputType() {
        return this.mSearchSrcTextView.getInputType();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int r3, Rect r4) {
        if (this.mClearingFocus == false) goto L6;
        return false;
    L6:
        if (isFocusable() == true) goto L9;
        return false;
    L9:
        if (isIconified() == true) goto L15;
        boolean r5 = this.mSearchSrcTextView.requestFocus(r3, r4);
        if (r5 == false) goto L13;
        updateViewsVisibility(false);
    L13:
        return r5;
    L15:
        return super.requestFocus(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.mClearingFocus = true;
        super.clearFocus();
        this.mSearchSrcTextView.clearFocus();
        this.mSearchSrcTextView.setImeVisibility(false);
        this.mClearingFocus = false;
    }

    public void setOnQueryTextListener(OnQueryTextListener r1) {
        this.mOnQueryChangeListener = r1;
    }

    public void setOnCloseListener(OnCloseListener r1) {
        this.mOnCloseListener = r1;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener r1) {
        this.mOnQueryTextFocusChangeListener = r1;
    }

    public void setOnSuggestionListener(OnSuggestionListener r1) {
        this.mOnSuggestionListener = r1;
    }

    public void setOnSearchClickListener(View.OnClickListener r1) {
        this.mOnSearchClickListener = r1;
    }

    public CharSequence getQuery() {
        return this.mSearchSrcTextView.getText();
    }

    public void setQuery(CharSequence r3, boolean r4) {
        this.mSearchSrcTextView.setText(r3);
        if (r3 == null) goto L5;
        SearchAutoComplete r0 = this.mSearchSrcTextView;
        r0.setSelection(r0.length());
        this.mUserQuery = r3;
    L5:
        if (r4 == true) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        onSubmitQuery();
        return;
    }

    public void setQueryHint(CharSequence r1) {
        this.mQueryHint = r1;
        updateQueryHint();
    }

    public CharSequence getQueryHint() {
        CharSequence r0 = this.mQueryHint;
        if (r0 == null) goto L5;
        return r0;
    L5:
        SearchableInfo r1 = this.mSearchable;
        if (r1 == null) goto L12;
        if (r1.getHintId() == 0) goto L12;
        return getContext().getText(this.mSearchable.getHintId());
    L12:
        return this.mDefaultQueryHint;
    }

    public void setIconifiedByDefault(boolean r2) {
        if (this.mIconifiedByDefault != r2) goto L5;
        return;
    L5:
        this.mIconifiedByDefault = r2;
        updateViewsVisibility(r2);
        updateQueryHint();
    }

    public boolean isIconfiedByDefault() {
        return this.mIconifiedByDefault;
    }

    public void setIconified(boolean r1) {
        if (r1 == false) goto L5;
        onCloseClicked();
        return;
    L5:
        onSearchClicked();
    }

    public boolean isIconified() {
        return this.mIconified;
    }

    public void setSubmitButtonEnabled(boolean r1) {
        this.mSubmitButtonEnabled = r1;
        updateViewsVisibility(isIconified());
    }

    public boolean isSubmitButtonEnabled() {
        return this.mSubmitButtonEnabled;
    }

    public void setQueryRefinementEnabled(boolean r2) {
        this.mQueryRefinement = r2;
        CursorAdapter r1 = this.mSuggestionsAdapter;
        if ((r1 instanceof SuggestionsAdapter) == false) goto L10;
        SuggestionsAdapter r3 = (SuggestionsAdapter) r1;
        if (r2 == false) goto L7;
        int r4 = 2;
    L8:
        r3.setQueryRefinement(r4);
        return;
    L7:
        r4 = 1;
        goto L8
    }

    public boolean isQueryRefinementEnabled() {
        return this.mQueryRefinement;
    }

    public void setSuggestionsAdapter(CursorAdapter r1) {
        this.mSuggestionsAdapter = r1;
        this.mSearchSrcTextView.setAdapter(r1);
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.mSuggestionsAdapter;
    }

    public void setMaxWidth(int r1) {
        this.mMaxWidth = r1;
        requestLayout();
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int r4, int r5) {
        if (isIconified() == false) goto L6;
        super.onMeasure(r4, r5);
        return;
    L6:
        int r0 = View.MeasureSpec.getMode(r4);
        int r6 = View.MeasureSpec.getSize(r4);
        if (r0 == Integer.MIN_VALUE) goto L18;
        if (r0 == 0) goto L14;
        if (r0 != 1073741824) goto L22;
        int r1 = this.mMaxWidth;
        if (r1 <= 0) goto L22;
        r6 = Math.min(r1, r6);
    L22:
        int r2 = View.MeasureSpec.getMode(r5);
        int r7 = View.MeasureSpec.getSize(r5);
        if (r2 == Integer.MIN_VALUE) goto L27;
        if (r2 != 0) goto L28;
        r7 = getPreferredHeight();
    L28:
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r6, 1073741824), View.MeasureSpec.makeMeasureSpec(r7, 1073741824));
        return;
    L27:
        r7 = Math.min(getPreferredHeight(), r7);
        goto L28
    L14:
        r6 = this.mMaxWidth;
        if (r6 > 0) goto L22;
        r6 = getPreferredWidth();
        goto L22
    L18:
        int r3 = this.mMaxWidth;
        if (r3 <= 0) goto L21;
        r6 = Math.min(r3, r6);
        goto L22
    L21:
        r6 = Math.min(getPreferredWidth(), r6);
        goto L22
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (r1 == false) goto L10;
        getChildBoundsWithinSearchView(this.mSearchSrcTextView, this.mSearchSrcTextViewBounds);
        this.mSearchSrtTextViewBoundsExpanded.set(this.mSearchSrcTextViewBounds.left, 0, this.mSearchSrcTextViewBounds.right, r5 - r3);
        UpdatableTouchDelegate r6 = this.mTouchDelegate;
        if (r6 != null) goto L8;
        UpdatableTouchDelegate r7 = new UpdatableTouchDelegate(this.mSearchSrtTextViewBoundsExpanded, this.mSearchSrcTextViewBounds, this.mSearchSrcTextView);
        this.mTouchDelegate = r7;
        setTouchDelegate(r7);
        return;
    L8:
        r6.setBounds(this.mSearchSrtTextViewBoundsExpanded, this.mSearchSrcTextViewBounds);
        return;
    }

    private void getChildBoundsWithinSearchView(View r4, Rect r5) {
        r4.getLocationInWindow(this.mTemp);
        getLocationInWindow(this.mTemp2);
        int[] r0 = this.mTemp;
        int r2 = r0[1];
        int[] r3 = this.mTemp2;
        int r6 = r2 - r3[1];
        int r1 = r0[0] - r3[0];
        r5.set(r1, r6, r4.getWidth() + r1, r4.getHeight() + r6);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(androidx.appcompat.R.dimen.abc_search_view_preferred_width);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(androidx.appcompat.R.dimen.abc_search_view_preferred_height);
    }

    private void updateViewsVisibility(boolean r7) {
        this.mIconified = r7;
        int r0 = 0;
        if (r7 == false) goto L5;
        int r2 = 0;
    L6:
        boolean r3 = TextUtils.isEmpty(this.mSearchSrcTextView.getText());
        this.mSearchButton.setVisibility(r2);
        updateSubmitButton(!r3);
        View r4 = this.mSearchEditFrame;
        if (r7 == false) goto L9;
        int r8 = 8;
    L10:
        r4.setVisibility(r8);
        if (this.mCollapsedIcon.getDrawable() != null) goto L13;
    L14:
        r0 = 8;
    L15:
        this.mCollapsedIcon.setVisibility(r0);
        updateCloseButton();
        updateVoiceButton(r3);
        updateSubmitArea();
        return;
    L13:
        if (this.mIconifiedByDefault == false) goto L15;
    L9:
        r8 = 0;
        goto L10
    L5:
        r2 = 8;
        goto L6
    }

    private boolean hasVoiceSearch() {
        SearchableInfo r0 = this.mSearchable;
        if (r0 != null) goto L5;
    L18:
        return false;
    L5:
        if (r0.getVoiceSearchEnabled() == false) goto L18;
        if (this.mSearchable.getVoiceSearchLaunchWebSearch() == false) goto L10;
        Intent r1 = this.mVoiceWebSearchIntent;
    L13:
        if (r1 == null) goto L18;
        if (getContext().getPackageManager().resolveActivity(r1, 65536) == null) goto L18;
        return true;
    L10:
        if (this.mSearchable.getVoiceSearchLaunchRecognizer() == false) goto L12;
        r1 = this.mVoiceAppSearchIntent;
        goto L13
    L12:
        r1 = null;
        goto L13
    }

    private boolean isSubmitAreaEnabled() {
        if (this.mSubmitButtonEnabled == true) goto L7;
        if (this.mVoiceButtonEnabled == true) goto L7;
        return false;
    L7:
        if (isIconified() == true) goto L12;
        return true;
    L12:
        return false;
    }

    private void updateSubmitButton(boolean r2) {
        if (this.mSubmitButtonEnabled == true) goto L5;
    L12:
        int r3 = 8;
    L13:
        this.mGoButton.setVisibility(r3);
        return;
    L5:
        if (isSubmitAreaEnabled() == false) goto L12;
        if (hasFocus() == false) goto L12;
        if (r2 == false) goto L10;
    L11:
        r3 = 0;
        goto L13
    L10:
        if (this.mVoiceButtonEnabled == true) goto L12;
        goto L11
    }

    private void updateSubmitArea() {
        if (isSubmitAreaEnabled() == true) goto L5;
    L9:
        int r0 = 8;
    L10:
        this.mSubmitArea.setVisibility(r0);
        return;
    L5:
        if (this.mGoButton.getVisibility() != 0) goto L7;
    L8:
        r0 = 0;
        goto L10
    L7:
        if (this.mVoiceButton.getVisibility() != 0) goto L9;
        goto L8
    }

    private void updateCloseButton() {
        boolean r0 = TextUtils.isEmpty(this.mSearchSrcTextView.getText());
        int r1 = 0;
        if (r0 == true) goto L5;
    L10:
        boolean r2 = true;
    L11:
        ImageView r3 = this.mCloseButton;
        if (r2 == true) goto L15;
        r1 = 8;
    L15:
        r3.setVisibility(r1);
        Drawable r4 = this.mCloseButton.getDrawable();
        if (r4 == null) goto L22;
        if (r0 == true) goto L19;
        int[] r5 = ENABLED_STATE_SET;
    L20:
        r4.setState(r5);
        return;
    L19:
        r5 = EMPTY_STATE_SET;
        goto L20
    L22:
        return;
    L5:
        if (this.mIconifiedByDefault == true) goto L7;
    L9:
        r2 = false;
        goto L11
    L7:
        if (this.mExpandedInActionView == true) goto L9;
        goto L9
    }

    private void postUpdateFocusedState() {
        post(this.mUpdateDrawableStateRunnable);
    }

    void updateFocusedState() {
        if (this.mSearchSrcTextView.hasFocus() == false) goto L5;
        int[] r0 = FOCUSED_STATE_SET;
    L6:
        Drawable r1 = this.mSearchPlate.getBackground();
        if (r1 == null) goto L9;
        r1.setState(r0);
    L9:
        Drawable r2 = this.mSubmitArea.getBackground();
        if (r2 == null) goto L12;
        r2.setState(r0);
    L12:
        invalidate();
        return;
    L5:
        r0 = EMPTY_STATE_SET;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.mUpdateDrawableStateRunnable);
        post(this.mReleaseCursorRunnable);
        super.onDetachedFromWindow();
    }

    protected void onQueryRefine(CharSequence r1) {
        setQuery(r1);
    }

    boolean onSuggestionsKey(View r2, int r3, KeyEvent r4) {
        if (this.mSearchable != null) goto L6;
        return false;
    L6:
        if (this.mSuggestionsAdapter != null) goto L9;
        return false;
    L9:
        if (r4.getAction() == 0) goto L11;
    L35:
        return false;
    L11:
        if (r4.hasNoModifiers() == false) goto L35;
        if (r3 == 66) goto L34;
        if (r3 == 84) goto L34;
        if (r3 == 61) goto L34;
        if (r3 != 21) goto L22;
    L28:
        if (r3 != 21) goto L30;
        int r5 = 0;
    L31:
        this.mSearchSrcTextView.setSelection(r5);
        this.mSearchSrcTextView.setListSelection(0);
        this.mSearchSrcTextView.clearListSelection();
        this.mSearchSrcTextView.ensureImeVisible();
        return true;
    L30:
        r5 = this.mSearchSrcTextView.length();
        goto L31
    L22:
        if (r3 == 22) goto L28;
        if (r3 != 19) goto L35;
        this.mSearchSrcTextView.getListSelection();
        return false;
    L34:
        return onItemClicked(this.mSearchSrcTextView.getListSelection(), 0, null);
    }

    private CharSequence getDecoratedHint(CharSequence r5) {
        if (this.mIconifiedByDefault == true) goto L5;
    L9:
        return r5;
    L5:
        if (this.mSearchHintIcon == null) goto L9;
        int r0 = (int) (((double) this.mSearchSrcTextView.getTextSize()) * 1.25d);
        this.mSearchHintIcon.setBounds(0, 0, r0, r0);
        SpannableStringBuilder r1 = new SpannableStringBuilder("   ");
        r1.setSpan(new ImageSpan(this.mSearchHintIcon), 1, 2, 33);
        r1.append(r5);
        return r1;
    }

    private void updateQueryHint() {
        CharSequence r0 = getQueryHint();
        SearchAutoComplete r1 = this.mSearchSrcTextView;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r1.setHint(getDecoratedHint(r0));
    }

    private void updateSearchAutoComplete() {
        this.mSearchSrcTextView.setThreshold(this.mSearchable.getSuggestThreshold());
        this.mSearchSrcTextView.setImeOptions(this.mSearchable.getImeOptions());
        int r0 = this.mSearchable.getInputType();
        int r2 = 1;
        if ((r0 & 15) != 1) goto L7;
        r0 = r0 & (-65537);
        if (this.mSearchable.getSuggestAuthority() == null) goto L7;
        r0 = r0 | 589824;
    L7:
        this.mSearchSrcTextView.setInputType(r0);
        CursorAdapter r1 = this.mSuggestionsAdapter;
        if (r1 == null) goto L11;
        r1.changeCursor(null);
    L11:
        if (this.mSearchable.getSuggestAuthority() == null) goto L17;
        SuggestionsAdapter r3 = new SuggestionsAdapter(getContext(), this, this.mSearchable, this.mOutsideDrawablesCache);
        this.mSuggestionsAdapter = r3;
        this.mSearchSrcTextView.setAdapter(r3);
        SuggestionsAdapter r4 = (SuggestionsAdapter) this.mSuggestionsAdapter;
        if (this.mQueryRefinement == false) goto L15;
        r2 = 2;
    L15:
        r4.setQueryRefinement(r2);
        return;
    }

    private void updateVoiceButton(boolean r3) {
        int r1 = 8;
        if (this.mVoiceButtonEnabled == true) goto L5;
    L8:
        this.mVoiceButton.setVisibility(r1);
        return;
    L5:
        if (isIconified() == true) goto L8;
        if (r3 == false) goto L8;
        this.mGoButton.setVisibility(8);
        r1 = 0;
        goto L8
    }

    void onTextChanged(CharSequence r3) {
        Editable r0 = this.mSearchSrcTextView.getText();
        this.mUserQuery = r0;
        boolean r1 = TextUtils.isEmpty(r0);
        updateSubmitButton(!r1);
        updateVoiceButton(r1);
        updateCloseButton();
        updateSubmitArea();
        if (this.mOnQueryChangeListener != null) goto L5;
    L7:
        this.mOldQueryText = r3.toString();
        return;
    L5:
        if (TextUtils.equals(r3, this.mOldQueryText) == true) goto L7;
        this.mOnQueryChangeListener.onQueryTextChange(r3.toString());
        goto L7
    }

    void onSubmitQuery() {
        Editable r0 = this.mSearchSrcTextView.getText();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.getTrimmedLength(r0) <= 0) goto L16;
        OnQueryTextListener r1 = this.mOnQueryChangeListener;
        if (r1 == null) goto L11;
        if (r1.onQueryTextSubmit(r0.toString()) == false) goto L11;
        return;
    L11:
        if (this.mSearchable == null) goto L13;
        launchQuerySearch(0, null, r0.toString());
    L13:
        this.mSearchSrcTextView.setImeVisibility(false);
        dismissSuggestions();
        return;
    }

    private void dismissSuggestions() {
        this.mSearchSrcTextView.dismissDropDown();
    }

    void onCloseClicked() {
        if (TextUtils.isEmpty(this.mSearchSrcTextView.getText()) == true) goto L5;
        this.mSearchSrcTextView.setText("");
        this.mSearchSrcTextView.requestFocus();
        this.mSearchSrcTextView.setImeVisibility(true);
        return;
    L5:
        if (this.mIconifiedByDefault == false) goto L14;
        OnCloseListener r0 = this.mOnCloseListener;
        if (r0 != null) goto L9;
    L10:
        clearFocus();
        updateViewsVisibility(true);
        return;
    L9:
        if (r0.onClose() == false) goto L10;
        return;
    }

    void onSearchClicked() {
        updateViewsVisibility(false);
        this.mSearchSrcTextView.requestFocus();
        this.mSearchSrcTextView.setImeVisibility(true);
        View.OnClickListener r0 = this.mOnSearchClickListener;
        if (r0 == null) goto L6;
        r0.onClick(this);
        return;
    }

    void onVoiceClicked() {
        SearchableInfo r0 = this.mSearchable;
        if (r0 == null) goto L17;
    L13:
        Log.w(LOG_TAG, "Could not find voice search activity");
        return;
    L6:
        if (r0.getVoiceSearchLaunchWebSearch() == false) goto L10;
        Intent r1 = createVoiceWebSearchIntent(this.mVoiceWebSearchIntent, r0);     // Catch: ActivityNotFoundException -> L13
        getContext().startActivity(r1);     // Catch: ActivityNotFoundException -> L13
        return;
    L10:
        if (r0.getVoiceSearchLaunchRecognizer() == false) goto L16;
        Intent r2 = createVoiceAppSearchIntent(this.mVoiceAppSearchIntent, r0);     // Catch: ActivityNotFoundException -> L13
        getContext().startActivity(r2);     // Catch: ActivityNotFoundException -> L13
        return;
    L16:
        return;
    }

    void onTextFocusChanged() {
        updateViewsVisibility(isIconified());
        postUpdateFocusedState();
        if (this.mSearchSrcTextView.hasFocus() == false) goto L6;
        forceSuggestionQuery();
        return;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r1) {
        super.onWindowFocusChanged(r1);
        postUpdateFocusedState();
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        updateViewsVisibility(true);
        this.mSearchSrcTextView.setImeOptions(this.mCollapsedImeOptions);
        this.mExpandedInActionView = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
        if (this.mExpandedInActionView == false) goto L5;
        return;
    L5:
        this.mExpandedInActionView = true;
        int r0 = this.mSearchSrcTextView.getImeOptions();
        this.mCollapsedImeOptions = r0;
        this.mSearchSrcTextView.setImeOptions(r0 | 33554432);
        this.mSearchSrcTextView.setText("");
        setIconified(false);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, androidx.appcompat.widget.SearchView$SavedState] */
    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        ?? r1 = new SavedState(super.onSaveInstanceState());
        r1.isIconified = isIconified();
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        updateViewsVisibility(r3.isIconified);
        requestLayout();
    }

    void adjustDropDownSizeAndPosition() {
        if (this.mDropDownAnchor.getWidth() <= 1) goto L14;
        Resources r0 = getContext().getResources();
        int r1 = this.mSearchPlate.getPaddingLeft();
        Rect r2 = new Rect();
        boolean r3 = ViewUtils.isLayoutRtl(this);
        if (this.mIconifiedByDefault == false) goto L7;
        int r4 = r0.getDimensionPixelSize(androidx.appcompat.R.dimen.abc_dropdownitem_icon_width) + r0.getDimensionPixelSize(androidx.appcompat.R.dimen.abc_dropdownitem_text_padding_left);
    L8:
        this.mSearchSrcTextView.getDropDownBackground().getPadding(r2);
        if (r3 == false) goto L11;
        int r5 = -r2.left;
    L12:
        this.mSearchSrcTextView.setDropDownHorizontalOffset(r5);
        int r6 = (((this.mDropDownAnchor.getWidth() + r2.left) + r2.right) + r4) - r1;
        this.mSearchSrcTextView.setDropDownWidth(r6);
        return;
    L11:
        r5 = r1 - (r2.left + r4);
        goto L12
    L7:
        r4 = 0;
        goto L8
    }

    boolean onItemClicked(int r1, int r2, String r3) {
        OnSuggestionListener r4 = this.mOnSuggestionListener;
        if (r4 != null) goto L5;
    L8:
        launchSuggestion(r1, 0, null);
        this.mSearchSrcTextView.setImeVisibility(false);
        dismissSuggestions();
        return true;
    L5:
        if (r4.onSuggestionClick(r1) == false) goto L8;
        return false;
    }

    boolean onItemSelected(int r2) {
        OnSuggestionListener r0 = this.mOnSuggestionListener;
        if (r0 != null) goto L5;
    L9:
        rewriteQueryFromSuggestion(r2);
        return true;
    L5:
        if (r0.onSuggestionSelect(r2) == false) goto L9;
        return false;
    }

    private void rewriteQueryFromSuggestion(int r3) {
        Editable r0 = this.mSearchSrcTextView.getText();
        Cursor r1 = this.mSuggestionsAdapter.getCursor();
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.moveToPosition(r3) == false) goto L13;
        CharSequence r4 = this.mSuggestionsAdapter.convertToString(r1);
        if (r4 == null) goto L11;
        setQuery(r4);
        return;
    L11:
        setQuery(r0);
        return;
    L13:
        setQuery(r0);
    }

    private boolean launchSuggestion(int r2, int r3, String r4) {
        Cursor r0 = this.mSuggestionsAdapter.getCursor();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.moveToPosition(r2) == false) goto L10;
        launchIntent(createIntentFromSuggestion(r0, r3, r4));
        return true;
    L10:
        return false;
    }

    private void launchIntent(Intent r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        getContext().startActivity(r3);     // Catch: RuntimeException -> L6
        return;
    L6:
        e = move-exception;
        Log.e(LOG_TAG, "Failed launch activity: " + r3, e);
    }

    private void setQuery(CharSequence r2) {
        this.mSearchSrcTextView.setText(r2);
        SearchAutoComplete r1 = this.mSearchSrcTextView;
        if (TextUtils.isEmpty(r2) == false) goto L5;
        int r3 = 0;
    L6:
        r1.setSelection(r3);
        return;
    L5:
        r3 = r2.length();
        goto L6
    }

    void launchQuerySearch(int r8, String r9, String r10) {
        Intent r7 = createIntent("android.intent.action.SEARCH", null, null, r10, r8, r9);
        getContext().startActivity(r7);
    }

    private Intent createIntent(String r2, Uri r3, String r4, String r5, int r6, String r7) {
        Intent r0 = new Intent(r2);
        r0.addFlags(268435456);
        if (r3 == null) goto L5;
        r0.setData(r3);
    L5:
        r0.putExtra("user_query", this.mUserQuery);
        if (r5 == null) goto L8;
        r0.putExtra("query", r5);
    L8:
        if (r4 == null) goto L10;
        r0.putExtra("intent_extra_data_key", r4);
    L10:
        Bundle r8 = this.mAppSearchData;
        if (r8 == null) goto L13;
        r0.putExtra("app_data", r8);
    L13:
        if (r6 == 0) goto L15;
        r0.putExtra("action_key", r6);
        r0.putExtra("action_msg", r7);
    L15:
        r0.setComponent(this.mSearchable.getSearchActivity());
        return r0;
    }

    private Intent createVoiceWebSearchIntent(Intent r1, SearchableInfo r2) {
        Intent r0 = new Intent(r1);
        ComponentName r3 = r2.getSearchActivity();
        if (r3 != null) goto L5;
        String r4 = null;
    L6:
        r0.putExtra("calling_package", r4);
        return r0;
    L5:
        r4 = r3.flattenToShortString();
        goto L6
    }

    private Intent createVoiceAppSearchIntent(Intent r8, SearchableInfo r9) {
        ComponentName r0 = r9.getSearchActivity();
        Intent r1 = new Intent("android.intent.action.SEARCH");
        r1.setComponent(r0);
        PendingIntent r2 = PendingIntent.getActivity(getContext(), 0, r1, 1107296256);
        Bundle r3 = new Bundle();
        Bundle r4 = this.mAppSearchData;
        if (r4 == null) goto L5;
        r3.putParcelable("app_data", r4);
    L5:
        Intent r5 = new Intent(r8);
        Resources r7 = getResources();
        if (r9.getVoiceLanguageModeId() == 0) goto L8;
        String r10 = r7.getString(r9.getVoiceLanguageModeId());
    L9:
        String r6 = null;
        if (r9.getVoicePromptTextId() == 0) goto L12;
        String r11 = r7.getString(r9.getVoicePromptTextId());
    L14:
        if (r9.getVoiceLanguageId() == 0) goto L16;
        String r12 = r7.getString(r9.getVoiceLanguageId());
    L18:
        if (r9.getVoiceMaxResults() == 0) goto L20;
        int r13 = r9.getVoiceMaxResults();
    L21:
        r5.putExtra("android.speech.extra.LANGUAGE_MODEL", r10);
        r5.putExtra("android.speech.extra.PROMPT", r11);
        r5.putExtra("android.speech.extra.LANGUAGE", r12);
        r5.putExtra("android.speech.extra.MAX_RESULTS", r13);
        if (r0 == null) goto L25;
        r6 = r0.flattenToShortString();
    L25:
        r5.putExtra("calling_package", r6);
        r5.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", r2);
        r5.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", r3);
        return r5;
    L20:
        r13 = 1;
        goto L21
    L16:
        r12 = null;
        goto L18
    L12:
        r11 = null;
        goto L14
    L8:
        r10 = "free_form";
        goto L9
    }

    private Intent createIntentFromSuggestion(Cursor r10, int r11, String r12) {
        String r0 = SuggestionsAdapter.getColumnString(r10, "suggest_intent_action");     // Catch: RuntimeException -> L20
        if (r0 != null) goto L6;
        r0 = this.mSearchable.getSuggestIntentAction();     // Catch: RuntimeException -> L20
    L6:
        if (r0 != null) goto L8;
        r0 = "android.intent.action.SEARCH";
    L8:
        String r3 = r0;
        String r1 = SuggestionsAdapter.getColumnString(r10, "suggest_intent_data");     // Catch: RuntimeException -> L20
        if (r1 != null) goto L11;
        r1 = this.mSearchable.getSuggestIntentData();     // Catch: RuntimeException -> L20
    L11:
        if (r1 == null) goto L15;
        String r2 = SuggestionsAdapter.getColumnString(r10, "suggest_intent_data_id");     // Catch: RuntimeException -> L20
        if (r2 == null) goto L15;
        r1 = r1 + "/" + Uri.encode(r2);     // Catch: RuntimeException -> L20
    L15:
        if (r1 != null) goto L17;
        Uri r4 = null;
    L18:
        return createIntent(r3, r4, SuggestionsAdapter.getColumnString(r10, "suggest_intent_extra_data"), SuggestionsAdapter.getColumnString(r10, "suggest_intent_query"), r11, r12);
    L17:
        r4 = Uri.parse(r1);     // Catch: RuntimeException -> L20
    L20:
        e = move-exception;
        int r13 = r10.getPosition();     // Catch: RuntimeException -> L24
    L25:
        Log.w(LOG_TAG, "Search suggestions cursor at row " + r13 + " returned exception.", e);
        return null;
    L24:
        r13 = -1;
        goto L25
    }

    void forceSuggestionQuery() {
        Api29Impl.refreshAutoCompleteResults(this.mSearchSrcTextView);
    }

    static boolean isLandscapeMode(Context r1) {
        if (r1.getResources().getConfiguration().orientation != 2) goto L6;
        return true;
    L6:
        return false;
    }
}
