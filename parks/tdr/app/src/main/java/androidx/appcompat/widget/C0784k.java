package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$drawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0784k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f7094b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C0784k f7095c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private N f7096a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.k$a */
    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    class a implements N.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f7097a = {R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f7098b = {R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f7099c = {R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f7100d = {R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f7101e = {R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f7102f = {R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};

        a() {
        }

        private boolean f(int[] iArr, int i5) {
            for (int i6 : iArr) {
                if (i6 == i5) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i5) {
            int iC = T.c(context, R$attr.colorControlHighlight);
            return new ColorStateList(new int[][]{T.f6910b, T.f6913e, T.f6911c, T.f6917i}, new int[]{T.b(context, R$attr.colorButtonNormal), p012c0.e.f(iC, i5), p012c0.e.f(iC, i5), i5});
        }

        private ColorStateList i(Context context) {
            return h(context, T.c(context, R$attr.colorAccent));
        }

        private ColorStateList j(Context context) {
            return h(context, T.c(context, R$attr.colorButtonNormal));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = T.e(context, R$attr.colorSwitchThumbNormal);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = T.f6910b;
                iArr2[0] = T.b(context, R$attr.colorSwitchThumbNormal);
                iArr[1] = T.f6914f;
                iArr2[1] = T.c(context, R$attr.colorControlActivated);
                iArr[2] = T.f6917i;
                iArr2[2] = T.c(context, R$attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = T.f6910b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = T.f6914f;
                iArr2[1] = T.c(context, R$attr.colorControlActivated);
                iArr[2] = T.f6917i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(N n5, Context context, int i5) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i5);
            Drawable drawableI = n5.i(context, R$drawable.abc_star_black_48dp);
            Drawable drawableI2 = n5.i(context, R$drawable.abc_star_half_black_48dp);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i5, PorterDuff.Mode mode) {
            if (G.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C0784k.f7094b;
            }
            drawable.setColorFilter(C0784k.e(i5, mode));
        }

        @Override // androidx.appcompat.widget.N.c
        public Drawable a(N n5, Context context, int i5) {
            if (i5 == R$drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{n5.i(context, R$drawable.abc_cab_background_internal_bg), n5.i(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i5 == R$drawable.abc_ratingbar_material) {
                return l(n5, context, R$dimen.abc_star_big);
            }
            if (i5 == R$drawable.abc_ratingbar_indicator_material) {
                return l(n5, context, R$dimen.abc_star_medium);
            }
            if (i5 == R$drawable.abc_ratingbar_small_material) {
                return l(n5, context, R$dimen.abc_star_small);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.N.c
        public ColorStateList b(Context context, int i5) {
            if (i5 == R$drawable.abc_edit_text_material) {
                return p021e.a.a(context, R$color.abc_tint_edittext);
            }
            if (i5 == R$drawable.abc_switch_track_mtrl_alpha) {
                return p021e.a.a(context, R$color.abc_tint_switch_track);
            }
            if (i5 == R$drawable.abc_switch_thumb_material) {
                return k(context);
            }
            if (i5 == R$drawable.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i5 == R$drawable.abc_btn_borderless_material) {
                return g(context);
            }
            if (i5 == R$drawable.abc_btn_colored_material) {
                return i(context);
            }
            if (i5 == R$drawable.abc_spinner_mtrl_am_alpha || i5 == R$drawable.abc_spinner_textfield_background_material) {
                return p021e.a.a(context, R$color.abc_tint_spinner);
            }
            if (f(this.f7098b, i5)) {
                return T.e(context, R$attr.colorControlNormal);
            }
            if (f(this.f7101e, i5)) {
                return p021e.a.a(context, R$color.abc_tint_default);
            }
            if (f(this.f7102f, i5)) {
                return p021e.a.a(context, R$color.abc_tint_btn_checkable);
            }
            if (i5 == R$drawable.abc_seekbar_thumb_material) {
                return p021e.a.a(context, R$color.abc_tint_seek_thumb);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:24:0x0051  */
        /* JADX WARN: Code duplicated, block: B:27:0x0062  */
        /* JADX WARN: Code duplicated, block: B:29:0x0066 A[RETURN] */
        @Override // androidx.appcompat.widget.N.c
        public boolean c(Context context, int i5, Drawable drawable) {
            int i6;
            boolean z4;
            int iRound;
            PorterDuff.Mode mode = C0784k.f7094b;
            if (f(this.f7097a, i5)) {
                i6 = R$attr.colorControlNormal;
            } else if (f(this.f7099c, i5)) {
                i6 = R$attr.colorControlActivated;
            } else {
                if (!f(this.f7100d, i5)) {
                    if (i5 == R$drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i6 = 16842800;
                        z4 = true;
                    } else {
                        if (i5 != R$drawable.abc_dialog_material_background) {
                            i6 = 0;
                            z4 = false;
                        }
                        iRound = -1;
                    }
                    if (z4) {
                        return false;
                    }
                    if (G.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(C0784k.e(T.c(context, i6), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    return true;
                }
                mode = PorterDuff.Mode.MULTIPLY;
                i6 = 16842801;
            }
            z4 = true;
            iRound = -1;
            if (z4) {
                return false;
            }
            if (G.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(C0784k.e(T.c(context, i6), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.N.c
        public PorterDuff.Mode d(int i5) {
            if (i5 == R$drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.N.c
        public boolean e(Context context, int i5, Drawable drawable) {
            if (i5 == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), T.c(context, R$attr.colorControlNormal), C0784k.f7094b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), T.c(context, R$attr.colorControlNormal), C0784k.f7094b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), T.c(context, R$attr.colorControlActivated), C0784k.f7094b);
                return true;
            }
            if (i5 != R$drawable.abc_ratingbar_material && i5 != R$drawable.abc_ratingbar_indicator_material && i5 != R$drawable.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), T.b(context, R$attr.colorControlNormal), C0784k.f7094b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), T.c(context, R$attr.colorControlActivated), C0784k.f7094b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), T.c(context, R$attr.colorControlActivated), C0784k.f7094b);
            return true;
        }
    }

    public static synchronized C0784k b() {
        try {
            if (f7095c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7095c;
    }

    public static synchronized PorterDuffColorFilter e(int i5, PorterDuff.Mode mode) {
        return N.k(i5, mode);
    }

    public static synchronized void h() {
        if (f7095c == null) {
            C0784k c0784k = new C0784k();
            f7095c = c0784k;
            c0784k.f7096a = N.g();
            f7095c.f7096a.t(new a());
        }
    }

    static void i(Drawable drawable, W w4, int[] iArr) {
        N.v(drawable, w4, iArr);
    }

    public synchronized Drawable c(Context context, int i5) {
        return this.f7096a.i(context, i5);
    }

    synchronized Drawable d(Context context, int i5, boolean z4) {
        return this.f7096a.j(context, i5, z4);
    }

    synchronized ColorStateList f(Context context, int i5) {
        return this.f7096a.l(context, i5);
    }

    public synchronized void g(Context context) {
        this.f7096a.r(context);
    }
}
