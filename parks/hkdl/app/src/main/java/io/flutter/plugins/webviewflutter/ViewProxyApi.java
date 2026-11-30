package io.flutter.plugins.webviewflutter;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ViewProxyApi extends PigeonApiView {

    /* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.ViewProxyApi$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType;

        static {
            int[] iArr = new int[WindowInsetsType.values().length];
            $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType = iArr;
            try {
                iArr[WindowInsetsType.SYSTEM_BARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.DISPLAY_CUTOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.CAPTION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.IME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.MANDATORY_SYSTEM_GESTURES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.NAVIGATION_BARS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.STATUS_BARS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.SYSTEM_GESTURES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[WindowInsetsType.TAPPABLE_ELEMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[OverScrollMode.values().length];
            $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode = iArr2;
            try {
                iArr2[OverScrollMode.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[OverScrollMode.IF_CONTENT_SCROLLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[OverScrollMode.NEVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[OverScrollMode.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ViewProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public static /* synthetic */ androidx.core.view.k1 c(View view, androidx.core.view.k1 k1Var) {
        return k1Var;
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public WebViewPoint getScrollPosition(View view) {
        return new WebViewPoint(view.getScrollX(), view.getScrollY());
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void scrollBy(View view, long j, long j2) {
        view.scrollBy((int) j, (int) j2);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void scrollTo(View view, long j, long j2) {
        view.scrollTo((int) j, (int) j2);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setHorizontalScrollBarEnabled(View view, boolean z) {
        view.setHorizontalScrollBarEnabled(z);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setInsetListenerToSetInsetsToZero(View view, List<? extends WindowInsetsType> list) {
        int i;
        if (list.isEmpty()) {
            androidx.core.view.q0.y0(view, new androidx.core.view.c0() { // from class: io.flutter.plugins.webviewflutter.s6
                public final androidx.core.view.k1 b(View view2, androidx.core.view.k1 k1Var) {
                    return ViewProxyApi.c(view2, k1Var);
                }
            });
            return;
        }
        Iterator<? extends WindowInsetsType> it = list.iterator();
        final int i2 = 0;
        while (it.hasNext()) {
            switch (AnonymousClass1.$SwitchMap$io$flutter$plugins$webviewflutter$WindowInsetsType[it.next().ordinal()]) {
                case 1:
                    i = androidx.core.view.k1.r.i();
                    break;
                case 2:
                    i = androidx.core.view.k1.r.c();
                    break;
                case 3:
                    i = androidx.core.view.k1.r.b();
                    break;
                case 4:
                    i = androidx.core.view.k1.r.d();
                    break;
                case 5:
                    i = androidx.core.view.k1.r.f();
                    break;
                case 6:
                    i = androidx.core.view.k1.r.g();
                    break;
                case 7:
                    i = androidx.core.view.k1.r.h();
                    break;
                case 8:
                    i = androidx.core.view.k1.r.j();
                    break;
                case 9:
                    i = androidx.core.view.k1.r.k();
                    break;
                default:
                    continue;
            }
            i2 |= i;
        }
        androidx.core.view.q0.y0(view, new androidx.core.view.c0() { // from class: io.flutter.plugins.webviewflutter.t6
            public final androidx.core.view.k1 b(View view2, androidx.core.view.k1 k1Var) {
                return new androidx.core.view.k1.a(k1Var).b(i2, i4.e.e).a();
            }
        });
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setOverScrollMode(View view, OverScrollMode overScrollMode) {
        int i = AnonymousClass1.$SwitchMap$io$flutter$plugins$webviewflutter$OverScrollMode[overScrollMode.ordinal()];
        if (i == 1) {
            view.setOverScrollMode(0);
            return;
        }
        if (i == 2) {
            view.setOverScrollMode(1);
        } else if (i == 3) {
            view.setOverScrollMode(2);
        } else if (i == 4) {
            throw getPigeonRegistrar().createUnknownEnumException(OverScrollMode.UNKNOWN);
        }
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public void setVerticalScrollBarEnabled(View view, boolean z) {
        view.setVerticalScrollBarEnabled(z);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiView
    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }
}
