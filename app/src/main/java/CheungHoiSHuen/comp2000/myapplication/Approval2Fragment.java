package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentApproval2Binding;

public class Approval2Fragment extends Fragment {

    private FragmentApproval2Binding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentApproval2Binding.inflate(inflater, container, false);
        return binding.getRoot();

    }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnReject.setOnClickListener(v ->
                NavHostFragment.findNavController(Approval2Fragment.this)
                        .navigate(R.id.action_Approval2Fragment_to_ApprovalRejectFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
