package com.baidu.mapapi.search.batch.geocode;

import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapapi.search.batch.common.BatchResult;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class ReverseGeoCodeBatchResult extends BatchResult<String> {

    @Properties(name = "batch_result")
    private List<String> e;

    @Override // com.baidu.mapapi.search.batch.common.BatchResult
    public List<String> getBatchResult() {
        return this.e;
    }

    public void setBatchResult(List<String> list) {
        this.e = list;
    }
}
