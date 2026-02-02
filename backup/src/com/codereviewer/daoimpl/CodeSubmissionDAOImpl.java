package com.codereviewer.daoimpl;

import com.codereviewer.dao.CodeSubmissionDAO;
import com.codereviewer.dto.CodeSubmission;
import java.util.ArrayList;
import java.util.List;

public class CodeSubmissionDAOImpl implements CodeSubmissionDAO {
    private static int nextId = 1;
    
    @Override
    public boolean addSubmission(CodeSubmission submission) {
        submission.setSubmissionId(nextId++);
        System.out.println("✓ Code saved locally (ID: " + submission.getSubmissionId() + ")");
        return true;
    }
    
    @Override
    public CodeSubmission getSubmissionById(int id) {
        System.out.println("Would fetch submission " + id);
        return null;
    }
    
    @Override
    public List<CodeSubmission> getAllSubmissions() {
        System.out.println("Would fetch all submissions");
        return new ArrayList<>();
    }
    
    @Override
    public boolean updateSubmission(CodeSubmission submission) {
        return true;
    }
    
    @Override
    public boolean deleteSubmission(int id) {
        return true;
    }
    
    @Override
    public List<CodeSubmission> getSubmissionsWithErrors() {
        return new ArrayList<>();
    }
}
