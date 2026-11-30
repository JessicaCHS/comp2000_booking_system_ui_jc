package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentCalendarBinding;

public class CalendarFragment extends Fragment {

    private FragmentCalendarBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentCalendarBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (binding.btnFindAvailableRoom != null) {
            binding.btnFindAvailableRoom.setOnClickListener(v ->
                    NavHostFragment.findNavController(CalendarFragment.this)
                            .navigate(R.id.action_CalendarFragment_to_ExploreRoomsFragment)
            );
        }
        if (binding.btnRoomA != null) {
            binding.btnRoomA.setOnClickListener(v ->
                    NavHostFragment.findNavController(CalendarFragment.this)
                            .navigate(R.id.action_CalendarFragment_to_RequestFragment)
            );
        }
        if (binding.btnRoomB != null) {
            binding.btnRoomB.setOnClickListener(v ->
                    NavHostFragment.findNavController(CalendarFragment.this)
                            .navigate(R.id.action_CalendarFragment_to_OccupiedRoomFragment)
            );
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}