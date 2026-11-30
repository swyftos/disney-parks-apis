package androidx.appcompat.widget;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class z extends Resources {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f1913a;

    public z(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1913a = resources;
    }

    final Drawable a(int i6) throws Resources.NotFoundException {
        return super.getDrawable(i6);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int i6) throws Resources.NotFoundException {
        return this.f1913a.getAnimation(i6);
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int i6) throws Resources.NotFoundException {
        return this.f1913a.getBoolean(i6);
    }

    @Override // android.content.res.Resources
    public int getColor(int i6) throws Resources.NotFoundException {
        return this.f1913a.getColor(i6);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i6) throws Resources.NotFoundException {
        return this.f1913a.getColorStateList(i6);
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        return this.f1913a.getConfiguration();
    }

    @Override // android.content.res.Resources
    public float getDimension(int i6) throws Resources.NotFoundException {
        return this.f1913a.getDimension(i6);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int i6) throws Resources.NotFoundException {
        return this.f1913a.getDimensionPixelOffset(i6);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int i6) throws Resources.NotFoundException {
        return this.f1913a.getDimensionPixelSize(i6);
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        return this.f1913a.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i6, Resources.Theme theme) throws Resources.NotFoundException {
        return l4.h.f(this.f1913a, i6, theme);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i6, int i7) throws Resources.NotFoundException {
        return l4.h.g(this.f1913a, i6, i7, null);
    }

    @Override // android.content.res.Resources
    public float getFraction(int i6, int i7, int i8) {
        return this.f1913a.getFraction(i6, i7, i8);
    }

    @Override // android.content.res.Resources
    public int getIdentifier(String str, String str2, String str3) {
        return this.f1913a.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int i6) throws Resources.NotFoundException {
        return this.f1913a.getIntArray(i6);
    }

    @Override // android.content.res.Resources
    public int getInteger(int i6) throws Resources.NotFoundException {
        return this.f1913a.getInteger(i6);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i6) throws Resources.NotFoundException {
        return this.f1913a.getLayout(i6);
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int i6) throws Resources.NotFoundException {
        return this.f1913a.getMovie(i6);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i6, int i7, Object... objArr) throws Resources.NotFoundException {
        return this.f1913a.getQuantityString(i6, i7, objArr);
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i6, int i7) throws Resources.NotFoundException {
        return this.f1913a.getQuantityText(i6, i7);
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int i6) throws Resources.NotFoundException {
        return this.f1913a.getResourceEntryName(i6);
    }

    @Override // android.content.res.Resources
    public String getResourceName(int i6) throws Resources.NotFoundException {
        return this.f1913a.getResourceName(i6);
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int i6) throws Resources.NotFoundException {
        return this.f1913a.getResourcePackageName(i6);
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int i6) throws Resources.NotFoundException {
        return this.f1913a.getResourceTypeName(i6);
    }

    @Override // android.content.res.Resources
    public String getString(int i6) throws Resources.NotFoundException {
        return this.f1913a.getString(i6);
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i6) throws Resources.NotFoundException {
        return this.f1913a.getStringArray(i6);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i6) throws Resources.NotFoundException {
        return this.f1913a.getText(i6);
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i6) throws Resources.NotFoundException {
        return this.f1913a.getTextArray(i6);
    }

    @Override // android.content.res.Resources
    public void getValue(int i6, TypedValue typedValue, boolean z5) throws Resources.NotFoundException {
        this.f1913a.getValue(i6, typedValue, z5);
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int i6, int i7, TypedValue typedValue, boolean z5) throws Resources.NotFoundException {
        this.f1913a.getValueForDensity(i6, i7, typedValue, z5);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int i6) throws Resources.NotFoundException {
        return this.f1913a.getXml(i6);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.f1913a.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int i6) throws Resources.NotFoundException {
        return this.f1913a.obtainTypedArray(i6);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i6) throws Resources.NotFoundException {
        return this.f1913a.openRawResource(i6);
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int i6) throws Resources.NotFoundException {
        return this.f1913a.openRawResourceFd(i6);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        this.f1913a.parseBundleExtra(str, attributeSet, bundle);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        this.f1913a.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        Resources resources = this.f1913a;
        if (resources != null) {
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i6, int i7, Resources.Theme theme) {
        return l4.h.g(this.f1913a, i6, i7, theme);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i6, int i7) throws Resources.NotFoundException {
        return this.f1913a.getQuantityString(i6, i7);
    }

    @Override // android.content.res.Resources
    public String getString(int i6, Object... objArr) throws Resources.NotFoundException {
        return this.f1913a.getString(i6, objArr);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i6, CharSequence charSequence) {
        return this.f1913a.getText(i6, charSequence);
    }

    @Override // android.content.res.Resources
    public void getValue(String str, TypedValue typedValue, boolean z5) throws Resources.NotFoundException {
        this.f1913a.getValue(str, typedValue, z5);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i6, TypedValue typedValue) throws Resources.NotFoundException {
        return this.f1913a.openRawResource(i6, typedValue);
    }
}
