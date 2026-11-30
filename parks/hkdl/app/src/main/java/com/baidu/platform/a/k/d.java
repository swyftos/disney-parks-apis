package com.baidu.platform.a.k;

import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherSearchOption;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends com.baidu.platform.base.a implements a {
    private OnGetWeatherResultListener g;

    @Override // com.baidu.platform.a.k.a
    public boolean a(WeatherSearchOption weatherSearchOption) {
        b bVar = new b();
        bVar.a(SearchType.WEATHER_SEARCH);
        return a(new c(weatherSearchOption), this.g, bVar);
    }

    @Override // com.baidu.platform.a.k.a
    public void a(OnGetWeatherResultListener onGetWeatherResultListener) {
        this.c.lock();
        this.g = onGetWeatherResultListener;
        this.c.unlock();
    }

    @Override // com.baidu.platform.a.k.a
    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
