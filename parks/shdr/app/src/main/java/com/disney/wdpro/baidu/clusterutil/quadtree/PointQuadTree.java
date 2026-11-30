package com.disney.wdpro.baidu.clusterutil.quadtree;

import com.disney.wdpro.baidu.clusterutil.projection.Bounds;
import com.disney.wdpro.baidu.clusterutil.projection.Point;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PointQuadTree {
    private final Bounds mBounds;
    private List<PointQuadTree> mChildren;
    private final int mDepth;
    private List<Item> mItems;

    public interface Item {
        Point getPoint();
    }

    public PointQuadTree(double d, double d2, double d3, double d4) {
        this(new Bounds(d, d2, d3, d4));
    }

    private PointQuadTree(double d, double d2, double d3, double d4, int i) {
        this(new Bounds(d, d2, d3, d4), i);
    }

    public PointQuadTree(Bounds bounds) {
        this(bounds, 0);
    }

    private PointQuadTree(Bounds bounds, int i) {
        this.mChildren = null;
        this.mBounds = bounds;
        this.mDepth = i;
    }

    private void insert(double d, double d2, Item item) {
        List<PointQuadTree> list = this.mChildren;
        if (list == null) {
            if (this.mItems == null) {
                this.mItems = new ArrayList();
            }
            this.mItems.add(item);
            if (this.mItems.size() <= 50 || this.mDepth >= 40) {
                return;
            }
            split();
            return;
        }
        Bounds bounds = this.mBounds;
        if (d2 < bounds.midY) {
            if (d < bounds.midX) {
                list.get(0).insert(d, d2, item);
                return;
            } else {
                list.get(1).insert(d, d2, item);
                return;
            }
        }
        if (d < bounds.midX) {
            list.get(2).insert(d, d2, item);
        } else {
            list.get(3).insert(d, d2, item);
        }
    }

    private boolean remove(double d, double d2, Item item) {
        List<PointQuadTree> list = this.mChildren;
        if (list == null) {
            return this.mItems.remove(item);
        }
        Bounds bounds = this.mBounds;
        if (d2 < bounds.midY) {
            return d < bounds.midX ? list.get(0).remove(d, d2, item) : list.get(1).remove(d, d2, item);
        }
        return d < bounds.midX ? list.get(2).remove(d, d2, item) : list.get(3).remove(d, d2, item);
    }

    private void search(Bounds bounds, Collection collection) {
        if (this.mBounds.intersects(bounds)) {
            List<PointQuadTree> list = this.mChildren;
            if (list != null) {
                Iterator<PointQuadTree> it = list.iterator();
                while (it.hasNext()) {
                    it.next().search(bounds, collection);
                }
            } else if (this.mItems != null) {
                if (bounds.contains(this.mBounds)) {
                    collection.addAll(this.mItems);
                    return;
                }
                for (Item item : this.mItems) {
                    if (bounds.contains(item.getPoint())) {
                        collection.add(item);
                    }
                }
            }
        }
    }

    private void split() {
        ArrayList arrayList = new ArrayList(4);
        this.mChildren = arrayList;
        Bounds bounds = this.mBounds;
        arrayList.add(new PointQuadTree(bounds.minX, bounds.midX, bounds.minY, bounds.midY, this.mDepth + 1));
        List<PointQuadTree> list = this.mChildren;
        Bounds bounds2 = this.mBounds;
        list.add(new PointQuadTree(bounds2.midX, bounds2.maxX, bounds2.minY, bounds2.midY, this.mDepth + 1));
        List<PointQuadTree> list2 = this.mChildren;
        Bounds bounds3 = this.mBounds;
        list2.add(new PointQuadTree(bounds3.minX, bounds3.midX, bounds3.midY, bounds3.maxY, this.mDepth + 1));
        List<PointQuadTree> list3 = this.mChildren;
        Bounds bounds4 = this.mBounds;
        list3.add(new PointQuadTree(bounds4.midX, bounds4.maxX, bounds4.midY, bounds4.maxY, this.mDepth + 1));
        List<Item> list4 = this.mItems;
        this.mItems = null;
        for (Item item : list4) {
            insert(item.getPoint().x, item.getPoint().y, item);
        }
    }

    public void add(Item item) {
        Point point = item.getPoint();
        if (this.mBounds.contains(point.x, point.y)) {
            insert(point.x, point.y, item);
        }
    }

    public void clear() {
        this.mChildren = null;
        List<Item> list = this.mItems;
        if (list != null) {
            list.clear();
        }
    }

    public boolean remove(Item item) {
        Point point = item.getPoint();
        if (this.mBounds.contains(point.x, point.y)) {
            return remove(point.x, point.y, item);
        }
        return false;
    }

    public Collection search(Bounds bounds) {
        ArrayList arrayList = new ArrayList();
        search(bounds, arrayList);
        return arrayList;
    }
}
