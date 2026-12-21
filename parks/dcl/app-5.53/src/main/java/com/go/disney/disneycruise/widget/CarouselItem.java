package com.go.disney.disneycruise.widget;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CarouselItem {
    private FragmentManager fragmentManager;
    private LifecycleOwner lifecycleOwner;
    private final List<CarouselPage> pages;
    private int placeholderResId;
    private boolean started;

    public CarouselItem(List<CarouselPage> list) {
        this.pages = list;
    }

    public List<CarouselPage> getPages() {
        return this.pages;
    }

    public LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public int getPlaceholderResId() {
        return this.placeholderResId;
    }

    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }

    public void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    public void setPlaceholderResId(int i) {
        this.placeholderResId = i;
    }

    public void setStarted(boolean z) {
        this.started = z;
    }
}
