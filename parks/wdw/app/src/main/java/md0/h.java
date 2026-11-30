package md0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.Projection;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.maps.android.ui.SquareTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import ld0.b;
import od0.Point;

/* JADX INFO: loaded from: classes36.dex */
public class h<T extends ld0.b> implements md0.a<T> {
    private boolean mAnimate;
    private long mAnimationDurationMs;
    private ld0.c.b<T> mClickListener;
    private final ld0.c<T> mClusterManager;
    private c<ld0.a<T>> mClusterMarkerCache;
    private Set<? extends ld0.a<T>> mClusters;
    private ShapeDrawable mColoredCircleBackground;
    private final float mDensity;
    private final Executor mExecutor;
    private final rd0.b mIconGenerator;
    private SparseArray<BitmapDescriptor> mIcons;
    private ld0.c.InterfaceC0016c<T> mInfoWindowClickListener;
    private ld0.c.d<T> mInfoWindowLongClickListener;
    private ld0.c.e<T> mItemClickListener;
    private ld0.c.f<T> mItemInfoWindowClickListener;
    private ld0.c.g<T> mItemInfoWindowLongClickListener;
    private final GoogleMap mMap;
    private c<T> mMarkerCache;
    private Set<e> mMarkers;
    private int mMinClusterSize;
    private final h<T>.g mViewModifier;
    private float mZoom;
    private static final int[] BUCKETS = {10, 20, 50, 100, 200, 500, 1000};
    private static final TimeInterpolator ANIMATION_INTERP = new DecelerateInterpolator();

    private class a extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        private final e a;
        private final Marker b;
        private final LatLng c;
        private final LatLng d;
        private boolean e;
        private nd0.b f;

        public void a() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1.0f);
            valueAnimatorOfFloat.setInterpolator(h.ANIMATION_INTERP);
            valueAnimatorOfFloat.setDuration(h.this.mAnimationDurationMs);
            valueAnimatorOfFloat.addUpdateListener(this);
            valueAnimatorOfFloat.addListener(this);
            valueAnimatorOfFloat.start();
        }

        public void b(nd0.b bVar) {
            this.f = bVar;
            this.e = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.e) {
                h.this.mMarkerCache.d(this.b);
                h.this.mClusterMarkerCache.d(this.b);
                this.f.a(this.b);
            }
            this.a.b = this.d;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (this.d == null || this.c == null || this.b == null) {
                return;
            }
            float animatedFraction = valueAnimator.getAnimatedFraction();
            LatLng latLng = this.d;
            double d = latLng.latitude;
            LatLng latLng2 = this.c;
            double d2 = latLng2.latitude;
            double d3 = animatedFraction;
            double d4 = ((d - d2) * d3) + d2;
            double dSignum = latLng.longitude - latLng2.longitude;
            if (Math.abs(dSignum) > 180.0d) {
                dSignum -= Math.signum(dSignum) * 360.0d;
            }
            this.b.setPosition(new LatLng(d4, (dSignum * d3) + this.c.longitude));
        }

        private a(e eVar, LatLng latLng, LatLng latLng2) {
            this.a = eVar;
            this.b = eVar.a;
            this.c = latLng;
            this.d = latLng2;
        }
    }

    private class b {
        private final ld0.a<T> a;
        private final Set<e> b;
        private final LatLng c;

        public b(ld0.a<T> aVar, Set<e> set, LatLng latLng) {
            this.a = aVar;
            this.b = set;
            this.c = latLng;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(h<T>.d dVar) {
            e eVar;
            e eVar2;
            if (h.this.f0(this.a)) {
                Marker markerA = h.this.mClusterMarkerCache.a(this.a);
                if (markerA == null) {
                    MarkerOptions markerOptions = new MarkerOptions();
                    LatLng position = this.c;
                    if (position == null) {
                        position = this.a.getPosition();
                    }
                    MarkerOptions markerOptionsPosition = markerOptions.position(position);
                    h.this.Z(this.a, markerOptionsPosition);
                    markerA = h.this.mClusterManager.g().i(markerOptionsPosition);
                    h.this.mClusterMarkerCache.c(this.a, markerA);
                    eVar = new e(markerA);
                    LatLng latLng = this.c;
                    if (latLng != null) {
                        dVar.b(eVar, latLng, this.a.getPosition());
                    }
                } else {
                    eVar = new e(markerA);
                    h.this.d0(this.a, markerA);
                }
                h.this.c0(this.a, markerA);
                this.b.add(eVar);
                return;
            }
            for (T t : this.a.getItems()) {
                Marker markerA2 = h.this.mMarkerCache.a(t);
                if (markerA2 == null) {
                    MarkerOptions markerOptions2 = new MarkerOptions();
                    LatLng latLng2 = this.c;
                    if (latLng2 != null) {
                        markerOptions2.position(latLng2);
                    } else {
                        markerOptions2.position(t.getPosition());
                        if (t.e() != null) {
                            markerOptions2.zIndex(t.e().floatValue());
                        }
                    }
                    h.this.Y(t, markerOptions2);
                    markerA2 = h.this.mClusterManager.h().i(markerOptions2);
                    eVar2 = new e(markerA2);
                    h.this.mMarkerCache.c(t, markerA2);
                    LatLng latLng3 = this.c;
                    if (latLng3 != null) {
                        dVar.b(eVar2, latLng3, t.getPosition());
                    }
                } else {
                    eVar2 = new e(markerA2);
                    h.this.b0(t, markerA2);
                }
                h.this.a0(t, markerA2);
                this.b.add(eVar2);
            }
        }
    }

    private static class c<T> {
        private Map<T, Marker> a;
        private Map<Marker, T> b;

        public Marker a(T t) {
            return this.a.get(t);
        }

        public T b(Marker marker) {
            return this.b.get(marker);
        }

        public void c(T t, Marker marker) {
            this.a.put(t, marker);
            this.b.put(marker, t);
        }

        public void d(Marker marker) {
            T t = this.b.get(marker);
            this.b.remove(marker);
            this.a.remove(t);
        }

        private c() {
            this.a = new HashMap();
            this.b = new HashMap();
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class d extends Handler implements MessageQueue.IdleHandler {
        private final Lock a;
        private final Condition b;
        private Queue<h<T>.b> c;
        private Queue<h<T>.b> d;
        private Queue<Marker> e;
        private Queue<Marker> f;
        private Queue<h<T>.a> g;
        private boolean h;

        private void e() {
            if (!this.f.isEmpty()) {
                g(this.f.poll());
                return;
            }
            if (!this.g.isEmpty()) {
                this.g.poll().a();
                return;
            }
            if (!this.d.isEmpty()) {
                this.d.poll().b(this);
            } else if (!this.c.isEmpty()) {
                this.c.poll().b(this);
            } else {
                if (this.e.isEmpty()) {
                    return;
                }
                g(this.e.poll());
            }
        }

        private void g(Marker marker) {
            h.this.mMarkerCache.d(marker);
            h.this.mClusterMarkerCache.d(marker);
            h.this.mClusterManager.i().a(marker);
        }

        public void a(boolean z, h<T>.b bVar) {
            this.a.lock();
            sendEmptyMessage(0);
            if (z) {
                this.d.add(bVar);
            } else {
                this.c.add(bVar);
            }
            this.a.unlock();
        }

        public void b(e eVar, LatLng latLng, LatLng latLng2) {
            this.a.lock();
            this.g.add(new a(eVar, latLng, latLng2));
            this.a.unlock();
        }

        public void c(e eVar, LatLng latLng, LatLng latLng2) {
            this.a.lock();
            h<T>.a aVar = new a(eVar, latLng, latLng2);
            aVar.b(h.this.mClusterManager.i());
            this.g.add(aVar);
            this.a.unlock();
        }

        public boolean d() {
            try {
                this.a.lock();
                return (this.c.isEmpty() && this.d.isEmpty() && this.f.isEmpty() && this.e.isEmpty() && this.g.isEmpty()) ? false : true;
            } finally {
                this.a.unlock();
            }
        }

        public void f(boolean z, Marker marker) {
            this.a.lock();
            sendEmptyMessage(0);
            if (z) {
                this.f.add(marker);
            } else {
                this.e.add(marker);
            }
            this.a.unlock();
        }

        public void h() {
            while (d()) {
                sendEmptyMessage(0);
                this.a.lock();
                try {
                    try {
                        if (d()) {
                            this.b.await();
                        }
                        this.a.unlock();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    this.a.unlock();
                    throw th;
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.h) {
                Looper.myQueue().addIdleHandler(this);
                this.h = true;
            }
            removeMessages(0);
            this.a.lock();
            for (int i = 0; i < 10; i++) {
                try {
                    e();
                } catch (Throwable th) {
                    this.a.unlock();
                    throw th;
                }
            }
            if (d()) {
                sendEmptyMessageDelayed(0, 10L);
            } else {
                this.h = false;
                Looper.myQueue().removeIdleHandler(this);
                this.b.signalAll();
            }
            this.a.unlock();
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }

        private d() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.a = reentrantLock;
            this.b = reentrantLock.newCondition();
            this.c = new LinkedList();
            this.d = new LinkedList();
            this.e = new LinkedList();
            this.f = new LinkedList();
            this.g = new LinkedList();
        }
    }

    private static class e {
        private final Marker a;
        private LatLng b;

        public boolean equals(Object obj) {
            if (obj instanceof e) {
                return this.a.equals(((e) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        private e(Marker marker) {
            this.a = marker;
            this.b = marker.getPosition();
        }
    }

    private class f implements Runnable {
        final Set<? extends ld0.a<T>> a;
        private Runnable b;
        private Projection c;
        private pd0.b d;
        private float e;

        public void a(Runnable runnable) {
            this.b = runnable;
        }

        public void b(float f) {
            this.e = f;
            this.d = new pd0.b(Math.pow(2.0d, Math.min(f, h.this.mZoom)) * 256.0d);
        }

        public void c(Projection projection) {
            this.c = projection;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            LatLngBounds latLngBoundsBuild;
            ArrayList arrayList;
            h hVar = h.this;
            if (!hVar.e0(hVar.P(hVar.mClusters), h.this.P(this.a))) {
                this.b.run();
                return;
            }
            ArrayList arrayList2 = null;
            d dVar = new d();
            float f = this.e;
            boolean z = f > h.this.mZoom;
            float f2 = f - h.this.mZoom;
            Set<e> set = h.this.mMarkers;
            try {
                latLngBoundsBuild = this.c.getVisibleRegion().latLngBounds;
            } catch (Exception e) {
                e.printStackTrace();
                latLngBoundsBuild = LatLngBounds.builder().include(new LatLng(0.0d, 0.0d)).build();
            }
            if (h.this.mClusters == null || !h.this.mAnimate) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (ld0.a<T> aVar : h.this.mClusters) {
                    if (h.this.f0(aVar) && latLngBoundsBuild.contains(aVar.getPosition())) {
                        arrayList.add(this.d.b(aVar.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (ld0.a<T> aVar2 : this.a) {
                boolean zContains = latLngBoundsBuild.contains(aVar2.getPosition());
                if (z && zContains && h.this.mAnimate) {
                    Point pointI = h.this.I(arrayList, this.d.b(aVar2.getPosition()));
                    if (pointI != null) {
                        dVar.a(true, new b(aVar2, setNewSetFromMap, this.d.a(pointI)));
                    } else {
                        dVar.a(true, new b(aVar2, setNewSetFromMap, null));
                    }
                } else {
                    dVar.a(zContains, new b(aVar2, setNewSetFromMap, null));
                }
            }
            dVar.h();
            set.removeAll(setNewSetFromMap);
            if (h.this.mAnimate) {
                arrayList2 = new ArrayList();
                for (ld0.a<T> aVar3 : this.a) {
                    if (h.this.f0(aVar3) && latLngBoundsBuild.contains(aVar3.getPosition())) {
                        arrayList2.add(this.d.b(aVar3.getPosition()));
                    }
                }
            }
            for (e eVar : set) {
                boolean z2 = eVar.b != null && latLngBoundsBuild.contains(eVar.b);
                if (z || f2 <= -3.0f || !z2 || !h.this.mAnimate) {
                    dVar.f(z2, eVar.a);
                } else {
                    Point pointI2 = h.this.I(arrayList2, this.d.b(eVar.b));
                    if (pointI2 != null) {
                        dVar.c(eVar, eVar.b, this.d.a(pointI2));
                    } else {
                        dVar.f(true, eVar.a);
                    }
                }
            }
            dVar.h();
            h.this.mMarkers = setNewSetFromMap;
            h.this.mClusters = this.a;
            h.this.mZoom = f;
            this.b.run();
        }

        private f(Set<? extends ld0.a<T>> set) {
            this.a = set;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    class g extends Handler {
        private boolean a;
        private h<T>.f b;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            sendEmptyMessage(1);
        }

        public void c(Set<? extends ld0.a<T>> set) {
            synchronized (this) {
                this.b = new f(set);
            }
            sendEmptyMessage(0);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            h<T>.f fVar;
            if (message.what == 1) {
                this.a = false;
                if (this.b != null) {
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            removeMessages(0);
            if (this.a || this.b == null) {
                return;
            }
            Projection projection = h.this.mMap.getProjection();
            synchronized (this) {
                fVar = this.b;
                this.b = null;
                this.a = true;
            }
            fVar.a(new Runnable() { // from class: md0.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b();
                }
            });
            fVar.c(projection);
            fVar.b(h.this.mMap.getCameraPosition().zoom);
            h.this.mExecutor.execute(fVar);
        }

        private g() {
            this.a = false;
            this.b = null;
        }
    }

    public h(Context context, GoogleMap googleMap, ld0.c<T> cVar) {
        this(context, googleMap, cVar, Executors.newSingleThreadExecutor());
    }

    private static double H(Point point, Point point2) {
        double d2 = point.x;
        double d3 = point2.x;
        double d4 = (d2 - d3) * (d2 - d3);
        double d5 = point.y;
        double d6 = point2.y;
        return d4 + ((d5 - d6) * (d5 - d6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Point I(List<Point> list, Point point) {
        Point point2 = null;
        if (list != null && !list.isEmpty()) {
            int iD = this.mClusterManager.f().d();
            double d2 = iD * iD;
            for (Point point3 : list) {
                double dH = H(point3, point);
                if (dH < d2) {
                    point2 = point3;
                    d2 = dH;
                }
            }
        }
        return point2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends ld0.a<T>> P(Set<? extends ld0.a<T>> set) {
        return set != null ? Collections.unmodifiableSet(set) : Collections.EMPTY_SET;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Q(Marker marker) {
        ld0.c.e<T> eVar = this.mItemClickListener;
        return eVar != null && eVar.a(this.mMarkerCache.b(marker));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(Marker marker) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Marker marker) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean T(Marker marker) {
        ld0.c.b<T> bVar = this.mClickListener;
        return bVar != null && bVar.a(this.mClusterMarkerCache.b(marker));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Marker marker) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Marker marker) {
    }

    private LayerDrawable W() {
        this.mColoredCircleBackground = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.mColoredCircleBackground});
        int i = (int) (this.mDensity * 3.0f);
        layerDrawable.setLayerInset(1, i, i, i, i);
        return layerDrawable;
    }

    private SquareTextView X(Context context) {
        SquareTextView squareTextView = new SquareTextView(context);
        squareTextView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        squareTextView.setId(kd0.d.amu_text);
        int i = (int) (this.mDensity * 12.0f);
        squareTextView.setPadding(i, i, i, i);
        return squareTextView;
    }

    protected int J(ld0.a<T> aVar) {
        int size = aVar.getSize();
        int i = 0;
        if (size <= BUCKETS[0]) {
            return size;
        }
        while (true) {
            int[] iArr = BUCKETS;
            if (i >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i2 = i + 1;
            if (size < iArr[i2]) {
                return iArr[i];
            }
            i = i2;
        }
    }

    protected String K(int i) {
        if (i < BUCKETS[0]) {
            return String.valueOf(i);
        }
        return i + "+";
    }

    public int L(int i) {
        return kd0.f.amu_ClusterIcon_TextAppearance;
    }

    public int M(int i) {
        float fMin = 300.0f - Math.min(i, 300.0f);
        return Color.HSVToColor(new float[]{((fMin * fMin) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    protected BitmapDescriptor N(ld0.a<T> aVar) {
        int iJ = J(aVar);
        BitmapDescriptor bitmapDescriptor = this.mIcons.get(iJ);
        if (bitmapDescriptor != null) {
            return bitmapDescriptor;
        }
        this.mColoredCircleBackground.getPaint().setColor(M(iJ));
        this.mIconGenerator.i(L(iJ));
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(this.mIconGenerator.d(K(iJ)));
        this.mIcons.put(iJ, bitmapDescriptorFromBitmap);
        return bitmapDescriptorFromBitmap;
    }

    public Marker O(T t) {
        return this.mMarkerCache.a(t);
    }

    protected void Y(T t, MarkerOptions markerOptions) {
        if (t.getTitle() != null && t.b() != null) {
            markerOptions.title(t.getTitle());
            markerOptions.snippet(t.b());
        } else if (t.getTitle() != null) {
            markerOptions.title(t.getTitle());
        } else if (t.b() != null) {
            markerOptions.title(t.b());
        }
        if (t.e() != null) {
            markerOptions.zIndex(t.e().floatValue());
        }
    }

    protected void Z(ld0.a<T> aVar, MarkerOptions markerOptions) {
        Float fE;
        markerOptions.icon(N(aVar));
        ArrayList arrayList = new ArrayList(aVar.getItems());
        if (arrayList.isEmpty() || (fE = ((ld0.b) arrayList.get(0)).e()) == null) {
            return;
        }
        markerOptions.zIndex(fE.floatValue());
    }

    @Override // md0.a
    public void a(ld0.c.e<T> eVar) {
        this.mItemClickListener = eVar;
    }

    protected void a0(T t, Marker marker) {
    }

    @Override // md0.a
    public void b(ld0.c.d<T> dVar) {
    }

    protected void b0(T t, Marker marker) {
        boolean z = true;
        boolean z2 = false;
        if (t.getTitle() == null || t.b() == null) {
            if (t.b() != null && !t.b().equals(marker.getTitle())) {
                marker.setTitle(t.b());
            } else if (t.getTitle() != null && !t.getTitle().equals(marker.getTitle())) {
                marker.setTitle(t.getTitle());
            }
            z2 = true;
        } else {
            if (!t.getTitle().equals(marker.getTitle())) {
                marker.setTitle(t.getTitle());
                z2 = true;
            }
            if (!t.b().equals(marker.getSnippet())) {
                marker.setSnippet(t.b());
                z2 = true;
            }
        }
        if (marker.getPosition().equals(t.getPosition())) {
            z = z2;
        } else {
            marker.setPosition(t.getPosition());
            if (t.e() != null) {
                marker.setZIndex(t.e().floatValue());
            }
        }
        if (z && marker.isInfoWindowShown()) {
            marker.showInfoWindow();
        }
    }

    protected void c0(ld0.a<T> aVar, Marker marker) {
    }

    @Override // md0.a
    public void d(ld0.c.f<T> fVar) {
    }

    protected void d0(ld0.a<T> aVar, Marker marker) {
        marker.setIcon(N(aVar));
    }

    @Override // md0.a
    public void e(Set<? extends ld0.a<T>> set) {
        this.mViewModifier.c(set);
    }

    protected boolean e0(Set<? extends ld0.a<T>> set, Set<? extends ld0.a<T>> set2) {
        return !set2.equals(set);
    }

    @Override // md0.a
    public void f(ld0.c.InterfaceC0016c<T> interfaceC0016c) {
    }

    protected boolean f0(ld0.a<T> aVar) {
        return aVar.getSize() >= this.mMinClusterSize;
    }

    @Override // md0.a
    public void g(ld0.c.g<T> gVar) {
    }

    @Override // md0.a
    public void h() {
        this.mClusterManager.h().m(new GoogleMap.OnMarkerClickListener() { // from class: md0.b
            public final boolean onMarkerClick(Marker marker) {
                return this.a.Q(marker);
            }
        });
        this.mClusterManager.h().k(new GoogleMap.OnInfoWindowClickListener() { // from class: md0.c
            public final void onInfoWindowClick(Marker marker) {
                this.a.R(marker);
            }
        });
        this.mClusterManager.h().l(new GoogleMap.OnInfoWindowLongClickListener() { // from class: md0.d
            public final void onInfoWindowLongClick(Marker marker) {
                this.a.S(marker);
            }
        });
        this.mClusterManager.g().m(new GoogleMap.OnMarkerClickListener() { // from class: md0.e
            public final boolean onMarkerClick(Marker marker) {
                return this.a.T(marker);
            }
        });
        this.mClusterManager.g().k(new GoogleMap.OnInfoWindowClickListener() { // from class: md0.f
            public final void onInfoWindowClick(Marker marker) {
                this.a.U(marker);
            }
        });
        this.mClusterManager.g().l(new GoogleMap.OnInfoWindowLongClickListener() { // from class: md0.g
            public final void onInfoWindowLongClick(Marker marker) {
                this.a.V(marker);
            }
        });
    }

    @Override // md0.a
    public void i() {
        this.mClusterManager.h().m(null);
        this.mClusterManager.h().k(null);
        this.mClusterManager.h().l(null);
        this.mClusterManager.g().m(null);
        this.mClusterManager.g().k(null);
        this.mClusterManager.g().l(null);
    }

    public T j(Marker marker) {
        return this.mMarkerCache.b(marker);
    }

    @Override // md0.a
    public void k(ld0.c.b<T> bVar) {
        this.mClickListener = bVar;
    }

    public h(Context context, GoogleMap googleMap, ld0.c<T> cVar, Executor executor) {
        this.mMarkers = Collections.newSetFromMap(new ConcurrentHashMap());
        this.mIcons = new SparseArray<>();
        this.mMarkerCache = new c<>();
        this.mMinClusterSize = 4;
        this.mClusterMarkerCache = new c<>();
        this.mViewModifier = new g();
        this.mMap = googleMap;
        this.mExecutor = executor;
        this.mAnimate = true;
        this.mAnimationDurationMs = 300L;
        this.mDensity = context.getResources().getDisplayMetrics().density;
        rd0.b bVar = new rd0.b(context);
        this.mIconGenerator = bVar;
        bVar.g(X(context));
        bVar.i(kd0.f.amu_ClusterIcon_TextAppearance);
        bVar.e(W());
        this.mClusterManager = cVar;
    }
}
