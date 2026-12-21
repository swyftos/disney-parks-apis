package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.widget.InfoBoxView;
import com.go.disney.disneycruise.onboard.data.content.model.Weather;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DestinationInfoForecastDelegate implements Delegate<ViewHolder, Weather> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Weather model) {
        holder.bind(model);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private InfoBoxView description;
        private InfoBoxView high;
        private InfoBoxView low;
        private InfoBoxView sunrise;
        private InfoBoxView sunset;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_destination_info_forecast, parent, false));
            this.description = (InfoBoxView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.forecast_description);
            this.high = (InfoBoxView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.forecast_high);
            this.low = (InfoBoxView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.forecast_low);
            this.sunrise = (InfoBoxView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.forecast_sunrise);
            this.sunset = (InfoBoxView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.forecast_sunset);
        }

        public void bind(Weather forecast) {
            String string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.destinationInfo_forecast_temperature_format);
            String str = DateUtils.format12HourTime(forecast.getSunriseTime());
            String str2 = DateUtils.format12HourTime(forecast.getSunsetTime());
            this.description.setDescription(forecast.getDescription());
            this.high.setDescription(String.format(string, Integer.valueOf(forecast.getHighTemperature().getFahrenheit()), Integer.valueOf(forecast.getHighTemperature().getCelsius())));
            this.low.setDescription(String.format(string, Integer.valueOf(forecast.getLowTemperature().getFahrenheit()), Integer.valueOf(forecast.getLowTemperature().getCelsius())));
            this.sunrise.setDescription(str);
            this.sunset.setDescription(str2);
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.destinationInfo_forecast_description, forecast.getDescription(), Integer.valueOf(forecast.getLowTemperature().getFahrenheit()), Integer.valueOf(forecast.getLowTemperature().getCelsius()), Integer.valueOf(forecast.getHighTemperature().getFahrenheit()), Integer.valueOf(forecast.getHighTemperature().getCelsius()), str, str2));
        }
    }
}
