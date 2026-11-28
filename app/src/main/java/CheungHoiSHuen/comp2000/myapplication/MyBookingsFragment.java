package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentMybookingsBinding;
import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentRequestFeedbackBinding;

public class MyBookingsFragment extends Fragment {

    private FragmentMybookingsBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentMybookingsBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnCancel.setOnClickListener(v ->
                NavHostFragment.findNavController(MyBookingsFragment.this)
                        .navigate(R.id.action_MyBookingsFragment_to_CancelFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
